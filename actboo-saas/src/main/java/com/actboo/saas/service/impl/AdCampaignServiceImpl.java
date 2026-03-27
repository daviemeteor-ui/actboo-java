package com.actboo.saas.service.impl;

import com.actboo.common.exception.BusinessException;
import com.actboo.common.result.PageResult;
import com.actboo.saas.dto.*;
import com.actboo.saas.entity.AdCampaign;
import com.actboo.saas.mapper.AdAccountMapper;
import com.actboo.saas.mapper.AdCampaignMapper;
import com.actboo.saas.service.AdCampaignService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdCampaignServiceImpl implements AdCampaignService {


    private final AdCampaignMapper campaignMapper;
    private final AdAccountMapper  accountMapper;

    public AdCampaignServiceImpl(AdCampaignMapper campaignMapper,
                               AdAccountMapper accountMapper) {
        this.campaignMapper = campaignMapper;
        this.accountMapper  = accountMapper;
    }

    @Override
    public List<Long> createCampaigns(Long userId, AddCampaignRequest req) {
        List<Long> ids = new ArrayList<>();
        for (Long accId : req.getAccountIds()) {
            var acc = accountMapper.selectById(accId);
            if (acc == null || acc.getDeleted() == 1) continue;
            AdCampaign camp = new AdCampaign();
            camp.setUserId(userId);
            camp.setAdAccountId(accId);
            camp.setPlatform(acc.getPlatform());
            camp.setName(req.getName());
            camp.setBidType(req.getBidType());
            camp.setBidAmount(req.getBidAmount() != null ? req.getBidAmount() : BigDecimal.valueOf(5));
            camp.setBudget(req.getBudget() != null ? req.getBudget() : BigDecimal.valueOf(500));
            camp.setStatus(0);
            camp.setSpend(BigDecimal.ZERO);
            camp.setImpressions(0L); camp.setClicks(0L); camp.setInstalls(0L);
            camp.setCtr(BigDecimal.ZERO); camp.setInstallRate(BigDecimal.ZERO);
            camp.setDeleted(0);
            campaignMapper.insert(camp);
            ids.add(camp.getId());
        }
        return ids;
    }

    @Override
    public PageResult<CampaignVO> pageCampaigns(Long userId, String keyword, Integer status,
                                                  Integer pageNum, Integer pageSize) {
        LambdaQueryWrapper<AdCampaign> w = new LambdaQueryWrapper<AdCampaign>()
            .eq(AdCampaign::getUserId, userId).eq(AdCampaign::getDeleted, 0)
            .like(StringUtils.hasText(keyword), AdCampaign::getName, keyword)
            .eq(status != null, AdCampaign::getStatus, status)
            .orderByDesc(AdCampaign::getCreatedAt);
        Page<AdCampaign> page = campaignMapper.selectPage(new Page<>(pageNum, pageSize), w);
        List<CampaignVO> vos = page.getRecords().stream().map(c -> {
            CampaignVO vo = new CampaignVO();
            BeanUtils.copyProperties(c, vo);
            var acc = accountMapper.selectById(c.getAdAccountId());
            if (acc != null) vo.setAccountName(acc.getAccountName());
            return vo;
        }).collect(Collectors.toList());
        return PageResult.of(page.getTotal(), pageNum, pageSize, vos);
    }

    @Override
    public void updateStatus(Long id, Long userId, Integer status) {
        AdCampaign c = campaignMapper.selectById(id);
        if (c == null || !c.getUserId().equals(userId)) throw new BusinessException("广告不存在");
        c.setStatus(status);
        campaignMapper.updateById(c);
    }

    @Override
    public void deleteCampaign(Long id, Long userId) {
        AdCampaign c = campaignMapper.selectById(id);
        if (c == null || !c.getUserId().equals(userId)) throw new BusinessException("广告不存在");
        c.setDeleted(1);
        campaignMapper.updateById(c);
    }
}
