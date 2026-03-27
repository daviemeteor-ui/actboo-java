package com.actboo.common.enums;

public enum UserTypeEnum {
    OPTIMIZER(0, "个人优化师"),
    ORG(1, "优化师组织"),
    STAFF(2, "运营人员"),
    ADMIN(9, "超级管理员");

    private final Integer code;
    private final String  desc;

    UserTypeEnum(Integer code, String desc) { this.code = code; this.desc = desc; }

    public Integer getCode() { return code; }
    public String  getDesc() { return desc; }

    public static UserTypeEnum of(Integer code) {
        for (UserTypeEnum e : values()) if (e.code.equals(code)) return e;
        return OPTIMIZER;
    }
}
