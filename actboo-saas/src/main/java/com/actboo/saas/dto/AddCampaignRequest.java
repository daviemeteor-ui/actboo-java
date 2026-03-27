package com.actboo.saas.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal; import java.util.List;
public class AddCampaignRequest {
    @NotBlank(message="广告名称不能为空") private String name;
    private String bidType = "CPC";
    private BigDecimal bidAmount; private BigDecimal budget;
    @NotEmpty(message="请选择广告账号") private List<Long> accountIds;
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getBidType(){return bidType;} public void setBidType(String v){bidType=v;}
    public BigDecimal getBidAmount(){return bidAmount;} public void setBidAmount(BigDecimal v){bidAmount=v;}
    public BigDecimal getBudget(){return budget;} public void setBudget(BigDecimal v){budget=v;}
    public List<Long> getAccountIds(){return accountIds;} public void setAccountIds(List<Long> v){accountIds=v;}
}
