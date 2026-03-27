package com.actboo.content.controller;

import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.content.entity.ContentArticle;
import com.actboo.content.mapper.ContentArticleMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@Tag(name = "文章接口")
@RestController
@RequestMapping("/api/cms/articles")
public class ArticleController {
    public ArticleController(ContentArticleMapper mapper) {
        this.mapper = mapper;
    }


    private final ContentArticleMapper mapper;

    @Operation(summary = "文章列表")
    @GetMapping
    public R<PageResult<ContentArticle>> list(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        LambdaQueryWrapper<ContentArticle> w = new LambdaQueryWrapper<ContentArticle>()
            .eq(ContentArticle::getDeleted, 0)
            .like(StringUtils.hasText(keyword), ContentArticle::getTitle, keyword)
            .orderByDesc(ContentArticle::getCreatedAt);
        Page<ContentArticle> page = mapper.selectPage(new Page<>(pageNum, pageSize), w);
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, page.getRecords()));
    }

    @Operation(summary = "发布文章")
    @PostMapping
    public R<Long> create(@RequestBody Map<String, Object> body) {
        ContentArticle a = new ContentArticle();
        a.setTitle((String) body.get("title"));
        a.setContent((String) body.get("content"));
        a.setCover((String) body.get("cover"));
        a.setCategory((String) body.getOrDefault("category", "资讯"));
        a.setType(Integer.parseInt(body.getOrDefault("type", "0").toString()));
        a.setStatus(Integer.parseInt(body.getOrDefault("status", "1").toString()));
        a.setViewCount(0L); a.setLikeCount(0L);
        a.setAuthorId(UserContext.getUserId());
        a.setPublishedAt(LocalDateTime.now()); a.setDeleted(0);
        mapper.insert(a);
        return R.ok("发布成功", a.getId());
    }

    @Operation(summary = "更新文章")
    @PutMapping("/{id}")
    public R<Void> update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        ContentArticle a = mapper.selectById(id);
        if (a == null) return R.fail("文章不存在");
        if (body.get("title") != null)    a.setTitle((String) body.get("title"));
        if (body.get("content") != null)  a.setContent((String) body.get("content"));
        if (body.get("status") != null)   a.setStatus(Integer.parseInt(body.get("status").toString()));
        if (body.get("category") != null) a.setCategory((String) body.get("category"));
        mapper.updateById(a);
        return R.ok("更新成功", null);
    }

    @Operation(summary = "删除文章")
    @DeleteMapping("/{id}")
    public R<Void> delete(@PathVariable Long id) {
        ContentArticle a = mapper.selectById(id);
        if (a != null) { a.setDeleted(1); mapper.updateById(a); }
        return R.ok("已删除", null);
    }
}
