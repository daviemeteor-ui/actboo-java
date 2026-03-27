package com.actboo.user.service.impl;

import com.actboo.common.exception.BusinessException;
import com.actboo.common.result.PageResult;
import com.actboo.user.dto.*;
import com.actboo.user.entity.*;
import com.actboo.user.mapper.*;
import com.actboo.user.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {


    private final UserMapper userMapper;
    private final UserOptimizerMapper optimizerMapper;
    private final UserOrganizationMapper orgMapper;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserServiceImpl(UserMapper userMapper, UserOptimizerMapper optimizerMapper, UserOrganizationMapper orgMapper) {
        this.userMapper = userMapper;
        this.optimizerMapper = optimizerMapper;
        this.orgMapper = orgMapper;
    }

    @Override
    public UserProfileDTO getProfile(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null || user.getDeleted() == 1) throw new BusinessException(404, "用户不存在");
        return buildDTO(user);
    }

    @Override
    @Transactional
    public void updateProfile(Long userId, UpdateProfileRequest req) {
        User user = userMapper.selectById(userId);
        if (user == null) throw new BusinessException(404, "用户不存在");
        if (StringUtils.hasText(req.getNickname())) user.setNickname(req.getNickname());
        if (StringUtils.hasText(req.getAvatar()))   user.setAvatar(req.getAvatar());
        if (StringUtils.hasText(req.getPhone()))    user.setPhone(req.getPhone());
        if (StringUtils.hasText(req.getEmail()))    user.setEmail(req.getEmail());
        userMapper.updateById(user);
        // update optimizer-specific fields
        if (user.getUserType() == 0) {
            UserOptimizer opt = optimizerMapper.selectOne(new LambdaQueryWrapper<UserOptimizer>()
                .eq(UserOptimizer::getUserId, userId).eq(UserOptimizer::getDeleted, 0));
            if (opt != null && StringUtils.hasText(req.getIntro())) {
                opt.setIntro(req.getIntro()); optimizerMapper.updateById(opt);
            }
        } else if (user.getUserType() == 1) {
            UserOrganization org = orgMapper.selectOne(new LambdaQueryWrapper<UserOrganization>()
                .eq(UserOrganization::getUserId, userId).eq(UserOrganization::getDeleted, 0));
            if (org != null) {
                if (StringUtils.hasText(req.getOrgName()))     org.setOrgName(req.getOrgName());
                if (StringUtils.hasText(req.getContact()))     org.setContact(req.getContact());
                if (StringUtils.hasText(req.getContactPhone())) org.setContactPhone(req.getContactPhone());
                orgMapper.updateById(org);
            }
        }
    }

    @Override
    public void changePassword(Long userId, ChangePasswordRequest req) {
        User user = userMapper.selectById(userId);
        if (!encoder.matches(req.getOldPassword(), user.getPassword()))
            throw new BusinessException("原密码错误");
        user.setPassword(encoder.encode(req.getNewPassword()));
        userMapper.updateById(user);
    }

    @Override
    public UserProfileDTO getUserById(Long userId) { return getProfile(userId); }

    @Override
    public void toggleStatus(Long userId, Integer status) {
        User user = new User(); user.setId(userId); user.setStatus(status);
        userMapper.updateById(user);
    }

    @Override
    public PageResult<UserProfileDTO> pageOptimizers(String keyword, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<User> w = new LambdaQueryWrapper<User>()
            .eq(User::getUserType, 0).eq(User::getDeleted, 0)
            .and(StringUtils.hasText(keyword), q -> q
                .like(User::getNickname, keyword).or().like(User::getUsername, keyword));
        Page<User> page = userMapper.selectPage(new Page<>(pageNum, pageSize), w);
        return PageResult.of(page.getTotal(), pageNum, pageSize,
            page.getRecords().stream().map(this::buildDTO).collect(Collectors.toList()));
    }

    @Override
    public PageResult<UserProfileDTO> pageOrganizations(String keyword, Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<User> w = new LambdaQueryWrapper<User>()
            .eq(User::getUserType, 1).eq(User::getDeleted, 0)
            .and(StringUtils.hasText(keyword), q -> q
                .like(User::getNickname, keyword).or().like(User::getUsername, keyword));
        Page<User> page = userMapper.selectPage(new Page<>(pageNum, pageSize), w);
        return PageResult.of(page.getTotal(), pageNum, pageSize,
            page.getRecords().stream().map(this::buildDTO).collect(Collectors.toList()));
    }

    private UserProfileDTO buildDTO(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        BeanUtils.copyProperties(user, dto);
        if (user.getUserType() == 0) {
            UserOptimizer opt = optimizerMapper.selectOne(new LambdaQueryWrapper<UserOptimizer>()
                .eq(UserOptimizer::getUserId, user.getId()).eq(UserOptimizer::getDeleted, 0));
            if (opt != null) {
                dto.setRealName(opt.getRealName()); dto.setLevel(opt.getLevel());
                dto.setExperience(opt.getExperience());
                dto.setWalletBalance(opt.getWalletBalance()); dto.setTotalIncome(opt.getTotalIncome());
                dto.setIntro(opt.getIntro());
            }
        } else if (user.getUserType() == 1) {
            UserOrganization org = orgMapper.selectOne(new LambdaQueryWrapper<UserOrganization>()
                .eq(UserOrganization::getUserId, user.getId()).eq(UserOrganization::getDeleted, 0));
            if (org != null) {
                dto.setOrgName(org.getOrgName()); dto.setContact(org.getContact());
                dto.setContactPhone(org.getContactPhone());
            }
        }
        return dto;
    }
}
