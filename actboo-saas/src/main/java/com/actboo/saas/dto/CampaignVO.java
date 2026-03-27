package com.actboo.saas.dto;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class CampaignVO {
    private Long id; private String name; private String platform;
    private String accountName; private String bidType;
    private BigDecimal bidAmount; private BigDecimal spend;
    private BigDecimal ctr; private BigDecimal installRate;
    private Integer status; private LocalDateTime createdAt;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getPlatform(){return platform;} public void setPlatform(String v){platform=v;}
    public String getAccountName(){return accountName;} public void setAccountName(String v){accountName=v;}
    public String getBidType(){return bidType;} public void setBidType(String v){bidType=v;}
    public BigDecimal getBidAmount(){return bidAmount;} public void setBidAmount(BigDecimal v){bidAmount=v;}
    public BigDecimal getSpend(){return spend;} public void setSpend(BigDecimal v){spend=v;}
    public BigDecimal getCtr(){return ctr;} public void setCtr(BigDecimal v){ctr=v;}
    public BigDecimal getInstallRate(){return installRate;} public void setInstallRate(BigDecimal v){installRate=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
