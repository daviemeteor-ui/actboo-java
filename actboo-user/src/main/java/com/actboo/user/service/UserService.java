package com.actboo.user.service;
import com.actboo.user.dto.*;
import com.actboo.common.result.PageResult;

public interface UserService {
    UserProfileDTO getProfile(Long userId);
    void updateProfile(Long userId, UpdateProfileRequest req);
    void changePassword(Long userId, ChangePasswordRequest req);
    UserProfileDTO getUserById(Long userId);
    void toggleStatus(Long userId, Integer status);
    PageResult<UserProfileDTO> pageOptimizers(String keyword, Integer pageNum, Integer pageSize);
    PageResult<UserProfileDTO> pageOrganizations(String keyword, Integer pageNum, Integer pageSize);
}
