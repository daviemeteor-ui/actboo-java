package com.actboo.saas.service;
import com.actboo.saas.dto.AddAccountRequest;
import com.actboo.saas.entity.AdAccount;
import java.util.List;

public interface AdAccountService {
    List<AdAccount> listByUser(Long userId);
    Long addAccount(Long userId, AddAccountRequest req);
    void toggleStatus(Long id, Long userId, Integer status);
    void deleteAccount(Long id, Long userId);
}
