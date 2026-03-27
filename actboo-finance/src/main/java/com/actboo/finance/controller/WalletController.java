package com.actboo.finance.controller;

import com.actboo.common.exception.BusinessException;
import com.actboo.common.result.PageResult;
import com.actboo.common.result.R;
import com.actboo.common.utils.UserContext;
import com.actboo.finance.entity.*;
import com.actboo.finance.mapper.*;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Tag(name = "钱包接口")
@RestController
@RequestMapping("/api/wallet")
public class WalletController {
    public WalletController(WalletTxnMapper txnMapper) {
        this.txnMapper = txnMapper;
    }


    private final WalletTxnMapper txnMapper;

    @Operation(summary = "流水列表")
    @GetMapping("/txns")
    public R<PageResult<WalletTxn>> txns(
            @RequestParam(required = false) String type,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize) {
        Long uid = UserContext.getUserId();
        LambdaQueryWrapper<WalletTxn> w = new LambdaQueryWrapper<WalletTxn>()
            .eq(WalletTxn::getUserId, uid)
            .eq(StringUtils.hasText(type), WalletTxn::getType, type)
            .orderByDesc(WalletTxn::getCreatedAt);
        Page<WalletTxn> page = txnMapper.selectPage(new Page<>(pageNum, pageSize), w);
        return R.ok(PageResult.of(page.getTotal(), pageNum, pageSize, page.getRecords()));
    }
}
