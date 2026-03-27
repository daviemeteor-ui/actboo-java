package com.actboo.auth.dto;

public class LoginResponse {
    private String  accessToken;
    private String  refreshToken;
    private Long    userId;
    private String  username;
    private String  nickname;
    private String  avatar;
    private Integer userType;
    private Long    expiresIn;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final LoginResponse r = new LoginResponse();
        public Builder accessToken(String v)  { r.accessToken = v;  return this; }
        public Builder refreshToken(String v) { r.refreshToken = v; return this; }
        public Builder userId(Long v)         { r.userId = v;       return this; }
        public Builder username(String v)     { r.username = v;     return this; }
        public Builder nickname(String v)     { r.nickname = v;     return this; }
        public Builder avatar(String v)       { r.avatar = v;       return this; }
        public Builder userType(Integer v)    { r.userType = v;     return this; }
        public Builder expiresIn(Long v)      { r.expiresIn = v;    return this; }
        public LoginResponse build()          { return r; }
    }

    public String  getAccessToken()  { return accessToken; }
    public String  getRefreshToken() { return refreshToken; }
    public Long    getUserId()       { return userId; }
    public String  getUsername()     { return username; }
    public String  getNickname()     { return nickname; }
    public String  getAvatar()       { return avatar; }
    public Integer getUserType()     { return userType; }
    public Long    getExpiresIn()    { return expiresIn; }
}
