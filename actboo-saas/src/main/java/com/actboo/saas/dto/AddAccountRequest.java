package com.actboo.saas.dto;
import jakarta.validation.constraints.*;
public class AddAccountRequest {
    @NotBlank(message="平台不能为空") private String platform;
    @NotBlank(message="账号ID不能为空") private String accountId;
    private String accountName; private String accessToken;
    public String getPlatform(){return platform;} public void setPlatform(String v){platform=v;}
    public String getAccountId(){return accountId;} public void setAccountId(String v){accountId=v;}
    public String getAccountName(){return accountName;} public void setAccountName(String v){accountName=v;}
    public String getAccessToken(){return accessToken;} public void setAccessToken(String v){accessToken=v;}
}
