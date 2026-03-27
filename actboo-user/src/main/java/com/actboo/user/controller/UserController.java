package com.actboo.user.controller;

import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.user.dto.*;
import com.actboo.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "用户接口")
@RestController
@RequestMapping("/api/user")
public class UserController {
    public UserController(UserService userService) {
        this.userService = userService;
    }


    private final UserService userService;

    @Operation(summary = "获取当前用户资料")
    @GetMapping("/profile")
    public R<UserProfileDTO> profile() {
        return R.ok(userService.getProfile(UserContext.getUserId()));
    }

    @Operation(summary = "更新用户资料")
    @PutMapping("/profile")
    public R<Void> updateProfile(@RequestBody UpdateProfileRequest req) {
        userService.updateProfile(UserContext.getUserId(), req);
        return R.ok("更新成功", null);
    }

    @Operation(summary = "修改密码")
    @PutMapping("/password")
    public R<Void> changePassword(@Valid @RequestBody ChangePasswordRequest req) {
        userService.changePassword(UserContext.getUserId(), req);
        return R.ok("密码修改成功", null);
    }

    @Operation(summary = "获取用户详情（管理员）")
    @GetMapping("/{userId}")
    public R<UserProfileDTO> getUserById(@PathVariable Long userId) {
        return R.ok(userService.getUserById(userId));
    }

    @Operation(summary = "启用/禁用用户")
    @PutMapping("/{userId}/status")
    public R<Void> toggleStatus(@PathVariable Long userId, @RequestParam Integer status) {
        userService.toggleStatus(userId, status);
        return R.ok("操作成功", null);
    }

    @Operation(summary = "分页查询优化师列表")
    @GetMapping("/optimizers")
    public R<PageResult<UserProfileDTO>> optimizers(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        return R.ok(userService.pageOptimizers(keyword, pageNum, pageSize));
    }

    @Operation(summary = "分页查询组织列表")
    @GetMapping("/organizations")
    public R<PageResult<UserProfileDTO>> organizations(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        return R.ok(userService.pageOrganizations(keyword, pageNum, pageSize));
    }
}
