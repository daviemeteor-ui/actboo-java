package com.actboo.user.dto;
import jakarta.validation.constraints.*;
public class BindMemberRequest {
    @NotBlank(message="用户名不能为空") private String username;
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
}
