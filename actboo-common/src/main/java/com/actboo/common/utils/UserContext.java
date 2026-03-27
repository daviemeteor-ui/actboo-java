package com.actboo.common.utils;

public class UserContext {
    private static final ThreadLocal<Long>   USER_ID   = new ThreadLocal<>();
    private static final ThreadLocal<String> USER_TYPE = new ThreadLocal<>();
    private static final ThreadLocal<String> USER_NAME = new ThreadLocal<>();

    public static void set(Long id, String type, String name) {
        USER_ID.set(id); USER_TYPE.set(type); USER_NAME.set(name);
    }
    public static Long   getUserId()   { return USER_ID.get(); }
    public static String getUserType() { return USER_TYPE.get(); }
    public static String getUserName() { return USER_NAME.get(); }
    public static void   clear()       { USER_ID.remove(); USER_TYPE.remove(); USER_NAME.remove(); }
}
