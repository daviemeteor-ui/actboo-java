package com.actboo.content.controller;

import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.content.entity.ContentCourse;
import com.actboo.content.mapper.ContentCourseMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Tag(name = "课程接口")
@RestController
@RequestMapping("/api/cms/courses")
public class CourseController {
    public CourseController(ContentCourseMapper mapper) {
        this.mapper = mapper;
    }


    private final ContentCourseMapper mapper;

    @GetMapping
    public R<PageResult<ContentCourse>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        LambdaQueryWrapper<ContentCourse> w = new LambdaQueryWrapper<ContentCourse>()
            .eq(ContentCourse::getDeleted, 0)
            .like(StringUtils.hasText(keyword), ContentCourse::getTitle, keyword)
            .orderByDesc(ContentCourse::getCreatedAt);
        Page<ContentCourse> page = mapper.selectPage(new Page<>(pageNum, pageSize), w);
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, page.getRecords()));
    }

    @PostMapping
    public R<Long> create(@RequestBody Map<String, Object> body) {
        ContentCourse c = new ContentCourse();
        c.setTitle((String) body.get("title"));
        c.setDescription((String) body.get("description"));
        c.setCategory((String) body.getOrDefault("category", "广告投放"));
        c.setPrice(new BigDecimal(body.getOrDefault("price", "0").toString()));
        c.setRequiredLevel(Integer.parseInt(body.getOrDefault("requiredLevel", "1").toString()));
        c.setStatus(Integer.parseInt(body.getOrDefault("status", "1").toString()));
        c.setLearnCount(0L); c.setAuthorId(UserContext.getUserId());
        c.setPublishedAt(LocalDateTime.now()); c.setDeleted(0);
        mapper.insert(c);
        return R.ok("发布成功", c.getId());
    }

    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        ContentCourse c = mapper.selectById(id);
        if (c != null) { c.setDeleted(1); mapper.updateById(c); }
        return R.ok("已删除", null);
    }
}
