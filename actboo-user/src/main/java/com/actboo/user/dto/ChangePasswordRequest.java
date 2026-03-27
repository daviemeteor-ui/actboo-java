package com.actboo.user.dto;
import jakarta.validation.constraints.*;
public class ChangePasswordRequest {
    @NotBlank private String oldPassword;
    @NotBlank @Size(min=6, message="新密码至少6位") private String newPassword;
    public String getOldPassword(){return oldPassword;} public void setOldPassword(String v){oldPassword=v;}
    public String getNewPassword(){return newPassword;} public void setNewPassword(String v){newPassword=v;}
}
