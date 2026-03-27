package com.actboo.user.dto;
import java.math.BigDecimal; import java.time.LocalDateTime;
public class UserProfileDTO {
    private Long id; private String username; private String nickname;
    private String avatar; private String phone; private String email;
    private Integer userType; private Integer status;
    private LocalDateTime lastLogin; private LocalDateTime createdAt;
    private String realName; private Integer level; private Integer experience;
    private BigDecimal walletBalance; private BigDecimal totalIncome; private String intro;
    private String orgName; private String contact; private String contactPhone;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getNickname(){return nickname;} public void setNickname(String v){nickname=v;}
    public String getAvatar(){return avatar;} public void setAvatar(String v){avatar=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public Integer getUserType(){return userType;} public void setUserType(Integer v){userType=v;}
    public Integer getStatus(){return status;} public void setStatus(Integer v){status=v;}
    public LocalDateTime getLastLogin(){return lastLogin;} public void setLastLogin(LocalDateTime v){lastLogin=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
    public String getRealName(){return realName;} public void setRealName(String v){realName=v;}
    public Integer getLevel(){return level;} public void setLevel(Integer v){level=v;}
    public Integer getExperience(){return experience;} public void setExperience(Integer v){experience=v;}
    public BigDecimal getWalletBalance(){return walletBalance;} public void setWalletBalance(BigDecimal v){walletBalance=v;}
    public BigDecimal getTotalIncome(){return totalIncome;} public void setTotalIncome(BigDecimal v){totalIncome=v;}
    public String getIntro(){return intro;} public void setIntro(String v){intro=v;}
    public String getOrgName(){return orgName;} public void setOrgName(String v){orgName=v;}
    public String getContact(){return contact;} public void setContact(String v){contact=v;}
    public String getContactPhone(){return contactPhone;} public void setContactPhone(String v){contactPhone=v;}
}
