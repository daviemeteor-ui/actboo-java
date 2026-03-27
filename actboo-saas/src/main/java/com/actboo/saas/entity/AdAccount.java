package com.actboo.saas.entity;
import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
@TableName("ad_account")
public class AdAccount {
    @TableId(type=IdType.AUTO) private Long id;
    private Long userId; private String platform;
    private String accountId; private String accountName;
    private String accessToken; private Integer status;
    @TableField(fill=FieldFill.INSERT) private LocalDateTime createdAt;
    @TableLogic private Integer deleted;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public String getPlatform(){return platform;} public void setPlatform(String v){platform=v;}
    public String getAccountId(){return accountId;} public void setAccountId(String v){accountId=v;}
    public String getAccountName(){return accountName;} public void setAccountName(String v){accountName=v;}
    public String getAccessToken(){return accessToken;} public void setAccessToken(String v){accessToken=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public Integer getDeleted(){return deleted;} public void setDeleted(Integer v){deleted=v;}
}
