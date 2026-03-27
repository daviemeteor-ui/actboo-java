package com.actboo.saas.controller;

import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.saas.dto.*;
import com.actboo.saas.service.AdCampaignService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "广告活动接口")
@RestController
@RequestMapping("/api/campaign")
public class AdCampaignController {
    public AdCampaignController(AdCampaignService service) {
        this.service = service;
    }


    private final AdCampaignService service;

    @Operation(summary = "发布广告（批量）")
    @PostMapping("/add")
    public R<Object> add(@Valid @RequestBody AddCampaignRequest req) {
        List<Long> ids = service.createCampaigns(UserContext.getUserId(), req);
        return R.ok("创建成功", java.util.Map.of("ids", ids, "count", ids.size()));
    }

    @Operation(summary = "分页查询广告列表")
    @GetMapping("/list")
    public R<PageResult<CampaignVO>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        return R.ok(service.pageCampaigns(UserContext.getUserId(), keyword, status, pageNum, pageSize));
    }

    @Operation(summary = "更新广告状态")
    @PutMapping("/{id}/status")
    public R<Void> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        service.updateStatus(id, UserContext.getUserId(), status);
        return R.ok("状态已更新", null);
    }

    @Operation(summary = "删除广告")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        service.deleteCampaign(id, UserContext.getUserId());
        return R.ok("已删除", null);
    }
}
