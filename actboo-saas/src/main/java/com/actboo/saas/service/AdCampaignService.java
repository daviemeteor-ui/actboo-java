package com.actboo.saas.service;
import com.actboo.common.result.PageResult;
import com.actboo.saas.dto.*;
import java.util.List;

public interface AdCampaignService {
    List<Long> createCampaigns(Long userId, AddCampaignRequest req);
    PageResult<CampaignVO> pageCampaigns(Long userId, String keyword, Integer status, Integer pageNum, Integer pageSize);
    void updateStatus(Long id, Long userId, Integer status);
    void deleteCampaign(Long id, Long userId);
}
