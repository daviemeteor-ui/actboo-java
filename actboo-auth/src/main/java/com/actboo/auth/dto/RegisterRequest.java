package com.actboo.auth.dto;

import jakarta.validation.constraints.*;

public class RegisterRequest {
    @NotBlank @Size(min=4, max=32, message="用户名4-32位")
    private String username;
    @NotBlank @Size(min=6, max=32, message="密码6-32位")
    private String password;
    private String nickname;
    private String phone;
    private String email;
    private Integer userType = 0;
    private String orgName;

    public String  getUsername() { return username; }
    public void    setUsername(String username) { this.username = username; }
    public String  getPassword() { return password; }
    public void    setPassword(String password) { this.password = password; }
    public String  getNickname() { return nickname; }
    public void    setNickname(String nickname) { this.nickname = nickname; }
    public String  getPhone()    { return phone; }
    public void    setPhone(String phone) { this.phone = phone; }
    public String  getEmail()    { return email; }
    public void    setEmail(String email) { this.email = email; }
    public Integer getUserType() { return userType; }
    public void    setUserType(Integer userType) { this.userType = userType != null ? userType : 0; }
    public String  getOrgName()  { return orgName; }
    public void    setOrgName(String orgName) { this.orgName = orgName; }
}
