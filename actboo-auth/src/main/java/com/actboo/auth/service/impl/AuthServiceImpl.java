package com.actboo.auth.service.impl;

import com.actboo.auth.dto.*;
import com.actboo.auth.entity.User;
import com.actboo.auth.mapper.UserMapper;
import com.actboo.auth.service.AuthService;
import com.actboo.common.exception.BusinessException;
import com.actboo.common.utils.JwtUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);
    private static final String TOKEN_BLACKLIST = "actboo:token:blacklist:";
    private static final String REFRESH_KEY     = "actboo:token:refresh:";

    private final UserMapper userMapper;
    private final StringRedisTemplate redis;
    private final BCryptPasswordEncoder encoder;

    @Value("${actboo.jwt.secret}")
    private String jwtSecret;
    @Value("${actboo.jwt.access-ttl:86400}")
    private Long accessTtl;
    @Value("${actboo.jwt.refresh-ttl:604800}")
    private Long refreshTtl;


    public AuthServiceImpl(UserMapper userMapper, StringRedisTemplate redis, BCryptPasswordEncoder encoder) {
        this.userMapper = userMapper;
        this.redis = redis;
        this.encoder = encoder;
    }

    @Override
    public LoginResponse login(LoginRequest req) {
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>()
            .eq(User::getUsername, req.getUsername())
            .eq(User::getDeleted, 0));
        if (user == null || !encoder.matches(req.getPassword(), user.getPassword())) {
            throw new BusinessException(401, "用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            throw new BusinessException(403, "账号已被禁用，请联系管理员");
        }
        user.setLastLogin(LocalDateTime.now());
        userMapper.updateById(user);

        String userType = resolveType(user.getUserType());
        String access   = JwtUtil.generate(jwtSecret, user.getId(), user.getUsername(), userType, false);
        String refresh  = JwtUtil.generate(jwtSecret, user.getId(), user.getUsername(), userType, true);
        redis.opsForValue().set(REFRESH_KEY + user.getId(), refresh, refreshTtl, TimeUnit.SECONDS);

        return LoginResponse.builder()
            .accessToken(access).refreshToken(refresh)
            .userId(user.getId()).username(user.getUsername())
            .nickname(user.getNickname()).avatar(user.getAvatar())
            .userType(user.getUserType()).expiresIn(accessTtl)
            .build();
    }

    @Override
    @Transactional
    public void register(RegisterRequest req) {
        Long count = userMapper.selectCount(new LambdaQueryWrapper<User>()
            .eq(User::getUsername, req.getUsername()).eq(User::getDeleted, 0));
        if (count > 0) throw new BusinessException("用户名已被占用");

        User user = new User();
        user.setUsername(req.getUsername());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setNickname(req.getNickname() != null ? req.getNickname() : req.getUsername());
        user.setPhone(req.getPhone());
        user.setEmail(req.getEmail());
        user.setUserType(req.getUserType() != null ? req.getUserType() : 0);
        user.setStatus(1);
        user.setDeleted(0);
        userMapper.insert(user);
        log.info("New user registered: {}", user.getUsername());
    }

    @Override
    public void logout(String token) {
        if (token == null) return;
        try {
            var claims = JwtUtil.parse(jwtSecret, token);
            long ttl = (claims.getExpiration().getTime() - System.currentTimeMillis()) / 1000;
            if (ttl > 0) redis.opsForValue().set(TOKEN_BLACKLIST + token, "1", ttl, TimeUnit.SECONDS);
            redis.delete(REFRESH_KEY + claims.get("userId"));
        } catch (Exception e) {
            log.warn("logout parse error: {}", e.getMessage());
        }
    }

    @Override
    public LoginResponse refreshToken(String refreshToken) {
        try {
            var claims  = JwtUtil.parse(jwtSecret, refreshToken);
            Long uid    = claims.get("userId", Long.class);
            String stored = redis.opsForValue().get(REFRESH_KEY + uid);
            if (!refreshToken.equals(stored)) throw new BusinessException(401, "refresh token 已失效");

            User user = userMapper.selectById(uid);
            if (user == null || user.getStatus() != 1) throw new BusinessException(401, "账号异常");

            String userType   = resolveType(user.getUserType());
            String newAccess  = JwtUtil.generate(jwtSecret, uid, user.getUsername(), userType, false);
            String newRefresh = JwtUtil.generate(jwtSecret, uid, user.getUsername(), userType, true);
            redis.opsForValue().set(REFRESH_KEY + uid, newRefresh, refreshTtl, TimeUnit.SECONDS);

            return LoginResponse.builder()
                .accessToken(newAccess).refreshToken(newRefresh)
                .userId(uid).username(user.getUsername())
                .userType(user.getUserType()).expiresIn(accessTtl)
                .build();
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(401, "token 无效或已过期");
        }
    }

    private String resolveType(Integer t) {
        return switch (t) {
            case 1  -> "org";
            case 2  -> "staff";
            case 9  -> "admin";
            default -> "optimizer";
        };
    }
}
