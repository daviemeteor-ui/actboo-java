package com.actboo.saas.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.math.BigDecimal; import java.time.LocalDateTime;
@TableName("ad_campaign")
public class AdCampaign {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private Long orgId; private Long adAccountId;
    private String name; private String platform; private String bidType;
    private BigDecimal bidAmount; private BigDecimal budget; private Integer status;
    private BigDecimal spend; private Long impressions; private Long clicks; private Long installs;
    private BigDecimal ctr; private BigDecimal installRate;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public Long getOrgId(){return orgId;} public void setOrgId(Long v){orgId=v;}
    public Long getAdAccountId(){return adAccountId;} public void setAdAccountId(Long v){adAccountId=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPlatform(){return platform;} public void setPlatform(String v){platform=v;}
    public String getBidType(){return bidType;} public void setBidType(String v){bidType=v;}
    public BigDecimal getBidAmount(){return bidAmount;} public void setBidAmount(BigDecimal v){bidAmount=v;}
    public BigDecimal getBudget(){return budget;} public void setBudget(BigDecimal v){budget=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public BigDecimal getSpend(){return spend;} public void setSpend(BigDecimal v){spend=v;}
    public Long getImpressions(){return impressions;} public void setImpressions(Long v){impressions=v;}
    public Long getClicks(){return clicks;} public void setClicks(Long v){clicks=v;}
    public Long getInstalls(){return installs;} public void setInstalls(Long v){installs=v;}
    public BigDecimal getCtr(){return ctr;} public void setCtr(BigDecimal v){ctr=v;}
    public BigDecimal getInstallRate(){return installRate;} public void setInstallRate(BigDecimal v){installRate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
