package com.actboo.saas.controller;

import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.saas.dto.AddMaterialRequest;
import com.actboo.saas.entity.AdMaterial;
import com.actboo.saas.mapper.AdMaterialMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "素材管理接口")
@RestController
@RequestMapping("/api/material")
public class AdMaterialController {
    public AdMaterialController(AdMaterialMapper materialMapper, ObjectMapper objectMapper) {
        this.materialMapper = materialMapper;
        this.objectMapper = objectMapper;
    }


    private final AdMaterialMapper materialMapper;
    private final ObjectMapper objectMapper;

    @Operation(summary = "素材分页列表")
    @GetMapping("/list")
    public R<PageResult<AdMaterial>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String tag,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "24") Integer pageSize) {
        Long uid = UserContext.getUserId();
        LambdaQueryWrapper<AdMaterial> w = new LambdaQueryWrapper<AdMaterial>()
            .eq(AdMaterial::getUserId, uid).eq(AdMaterial::getDeleted, 0)
            .like(StringUtils.hasText(keyword), AdMaterial::getName, keyword)
            .eq(type != null, AdMaterial::getType, type)
            .like(StringUtils.hasText(tag), AdMaterial::getTags, tag)
            .orderByDesc(AdMaterial::getCreatedAt);
        Page<AdMaterial> page = materialMapper.selectPage(new Page<>(pageNum, pageSize), w);
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, page.getRecords()));
    }

    @Operation(summary = "上传素材")
    @PostMapping("/add")
    public R<Long> add(@Valid @RequestBody AddMaterialRequest req) {
        AdMaterial m = new AdMaterial();
        m.setUserId(UserContext.getUserId());
        m.setName(req.getName()); m.setType(req.getType());
        m.setUrl(req.getUrl()); m.setThumbUrl(req.getThumbUrl());
        try { m.setTags(req.getTags() != null ? objectMapper.writeValueAsString(req.getTags()) : "[]"); }
        catch (Exception e) { m.setTags("[]"); }
        m.setDeleted(0);
        materialMapper.insert(m);
        return R.ok("上传成功", m.getId());
    }

    @Operation(summary = "删除素材")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        AdMaterial m = materialMapper.selectById(id);
        if (m != null && m.getUserId().equals(UserContext.getUserId())) { m.setDeleted(1); materialMapper.updateById(m); }
        return R.ok("已删除", null);
    }

    @Operation(summary = "获取标签列表")
    @GetMapping("/tags")
    public R<List<String>> tags() {
        var rows = materialMapper.selectList(new LambdaQueryWrapper<AdMaterial>()
            .eq(AdMaterial::getUserId, UserContext.getUserId()).eq(AdMaterial::getDeleted, 0)
            .select(AdMaterial::getTags));
        var tagSet = new java.util.TreeSet<String>();
        rows.forEach(r -> { try {
            List<?> ts = objectMapper.readValue(r.getTags() != null ? r.getTags() : "[]", List.class);
            ts.forEach(t -> tagSet.add(t.toString()));
        } catch (Exception ignored) {} });
        return R.ok(new java.util.ArrayList<>(tagSet));
    }
}
