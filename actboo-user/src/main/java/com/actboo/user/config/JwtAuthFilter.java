package com.actboo.user.config;

import com.actboo.common.utils.JwtUtil;
import com.actboo.common.utils.UserContext;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
    private final StringRedisTemplate redis;
    @Value("${actboo.jwt.secret}") private String secret;
    private static final List<String> WHITE_LIST = List.of("/api/auth/login", "/api/auth/register", "/api/health");
    private static final String BLACKLIST_PREFIX = "actboo:token:blacklist:";

    public JwtAuthFilter(StringRedisTemplate redis) { this.redis = redis; }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest  request  = (HttpServletRequest)  req;
        HttpServletResponse response = (HttpServletResponse) res;
        String path = request.getRequestURI();

        if (WHITE_LIST.stream().anyMatch(path::startsWith) || "OPTIONS".equals(request.getMethod())) {
            chain.doFilter(req, res); return;
        }
        String auth  = request.getHeader("Authorization");
        String token = (auth != null && auth.startsWith("Bearer ")) ? auth.substring(7) : null;
        if (token == null) { write401(response, "请先登录"); return; }
        if (Boolean.TRUE.equals(redis.hasKey(BLACKLIST_PREFIX + token))) { write401(response, "token已失效"); return; }
        try {
            Claims claims = JwtUtil.parse(secret, token);
            UserContext.set(claims.get("userId", Long.class),
                            claims.get("userType", String.class),
                            claims.get("username", String.class));
            chain.doFilter(req, res);
        } catch (Exception e) {
            log.warn("JWT parse error: {}", e.getMessage());
            write401(response, "token无效或已过期");
        } finally {
            UserContext.clear();
        }
    }

    private void write401(HttpServletResponse response, String msg) throws IOException {
        response.setStatus(401);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"code\":401,\"msg\":\"" + msg + "\",\"data\":null}");
    }
}
