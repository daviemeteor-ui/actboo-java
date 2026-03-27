package com.actboo.saas.controller;

import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.saas.dto.AddAccountRequest;
import com.actboo.saas.entity.AdAccount;
import com.actboo.saas.service.AdAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "广告账号接口")
@RestController
@RequestMapping("/api/ad/accounts")
public class AdAccountController {
    public AdAccountController(AdAccountService service) {
        this.service = service;
    }


    private final AdAccountService service;

    @Operation(summary = "获取账号列表")
    @GetMapping
    public R<List<AdAccount>> list() {
        return R.ok(service.listByUser(UserContext.getUserId()));
    }

    @Operation(summary = "绑定广告账号")
    @PostMapping
    public R<Long> add(@Valid @RequestBody AddAccountRequest req) {
        return R.ok("添加成功", service.addAccount(UserContext.getUserId(), req));
    }

    @Operation(summary = "切换账号状态")
    @PutMapping("/{id}/status")
    public R<Void> toggleStatus(@PathVariable Long id, @RequestParam Integer status) {
        service.toggleStatus(id, UserContext.getUserId(), status);
        return R.ok("操作成功", null);
    }

    @Operation(summary = "删除广告账号")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        service.deleteAccount(id, UserContext.getUserId());
        return R.ok("已删除", null);
    }
}
