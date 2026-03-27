package com.actboo.saas.service.impl;

import com.actboo.common.exception.BusinessException;
import com.actboo.saas.dto.AddAccountRequest;
import com.actboo.saas.entity.AdAccount;
import com.actboo.saas.mapper.AdAccountMapper;
import com.actboo.saas.service.AdAccountService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdAccountServiceImpl implements AdAccountService {


    private final AdAccountMapper mapper;

    public AdAccountServiceImpl(AdAccountMapper mapper) {
        this.mapper = mapper;
    }

    @Override
    public List<AdAccount> listByUser(Long userId) {
        return mapper.selectList(new LambdaQueryWrapper<AdAccount>()
            .eq(AdAccount::getUserId, userId).eq(AdAccount::getDeleted, 0)
            .orderByDesc(AdAccount::getCreatedAt));
    }

    @Override
    public Long addAccount(Long userId, AddAccountRequest req) {
        AdAccount acc = new AdAccount();
        acc.setUserId(userId);
        acc.setPlatform(req.getPlatform());
        acc.setAccountId(req.getAccountId());
        acc.setAccountName(req.getAccountName());
        acc.setAccessToken(req.getAccessToken());
        acc.setStatus(1);
        acc.setDeleted(0);
        mapper.insert(acc);
        return acc.getId();
    }

    @Override
    public void toggleStatus(Long id, Long userId, Integer status) {
        AdAccount acc = mapper.selectById(id);
        if (acc == null || !acc.getUserId().equals(userId)) throw new BusinessException("账号不存在");
        acc.setStatus(status);
        mapper.updateById(acc);
    }

    @Override
    public void deleteAccount(Long id, Long userId) {
        AdAccount acc = mapper.selectById(id);
        if (acc == null || !acc.getUserId().equals(userId)) throw new BusinessException("账号不存在");
        acc.setDeleted(1);
        mapper.updateById(acc);
    }
}
