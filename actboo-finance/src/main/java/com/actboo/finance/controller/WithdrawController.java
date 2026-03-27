package com.actboo.finance.controller;

import com.actboo.common.exception.BusinessException;
import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.finance.entity.WithdrawApply;
import com.actboo.finance.mapper.WithdrawApplyMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Tag(name = "提现接口")
@RestController
@RequestMapping("/api/withdraw")
public class WithdrawController {
    public WithdrawController(WithdrawApplyMapper mapper) {
        this.mapper = mapper;
    }


    private final WithdrawApplyMapper mapper;

    @Operation(summary = "申请提现")
    @PostMapping("/apply")
    public R<Long> apply(@RequestBody Map<String, Object> body) {
        BigDecimal amount = new BigDecimal(body.get("amount").toString());
        if (amount.compareTo(BigDecimal.valueOf(50)) < 0) throw new BusinessException("最低提现 ¥50");
        WithdrawApply apply = new WithdrawApply();
        apply.setUserId(UserContext.getUserId());
        apply.setAmount(amount);
        apply.setMethod((String) body.getOrDefault("method", "alipay"));
        apply.setAccount((String) body.get("account"));
        apply.setRealName((String) body.get("realName"));
        apply.setStatus(0);
        mapper.insert(apply);
        return R.ok("提现申请已提交，预计1-3个工作日到账", apply.getId());
    }

    @Operation(summary = "提现记录列表")
    @GetMapping("/list")
    public R<PageResult<WithdrawApply>> list(
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "false") Boolean all,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        LambdaQueryWrapper<WithdrawApply> w = new LambdaQueryWrapper<WithdrawApply>()
            .eq(!all, WithdrawApply::getUserId, UserContext.getUserId())
            .eq(status != null, WithdrawApply::getStatus, status)
            .orderByDesc(WithdrawApply::getAppliedAt);
        Page<WithdrawApply> page = mapper.selectPage(new Page<>(pageNum, pageSize), w);
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, page.getRecords()));
    }

    @Operation(summary = "审批通过（OMS）")
    @PostMapping("/{id}/approve")
    public R<Void> approve(@PathVariable Long id) {
        WithdrawApply apply = mapper.selectById(id);
        if (apply == null) throw new BusinessException("申请不存在");
        apply.setStatus(1); apply.setOperatorId(UserContext.getUserId());
        apply.setSettledAt(LocalDateTime.now());
        mapper.updateById(apply);
        return R.ok("已批准结算", null);
    }

    @Operation(summary = "拒绝（OMS）")
    @PostMapping("/{id}/reject")
    public R<Void> reject(@PathVariable Long id, @RequestBody Map<String, String> body) {
        WithdrawApply apply = mapper.selectById(id);
        if (apply == null) throw new BusinessException("申请不存在");
        apply.setStatus(2); apply.setRejectReason(body.getOrDefault("reason", "不符合条件"));
        apply.setOperatorId(UserContext.getUserId());
        mapper.updateById(apply);
        return R.ok("已拒绝", null);
    }
}
