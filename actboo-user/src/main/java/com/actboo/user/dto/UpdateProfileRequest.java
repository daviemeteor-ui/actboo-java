package com.actboo.user.dto;
public class UpdateProfileRequest {
    private String nickname; private String avatar; private String phone;
    private String email; private String intro; private String orgName;
    private String contact; private String contactPhone;
    public String getNickname(){return nickname;} public void setNickname(String v){nickname=v;}
    public String getAvatar(){return avatar;} public void setAvatar(String v){avatar=v;}
    public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getIntro(){return intro;} public void setIntro(String v){intro=v;}
    public String getOrgName(){return orgName;} public void setOrgName(String v){orgName=v;}
    public String getContact(){return contact;} public void setContact(String v){contact=v;}
    public String getContactPhone(){return contactPhone;} public void setContactPhone(String v){contactPhone=v;}
}
