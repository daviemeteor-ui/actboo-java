package com.actboo.common.result;

import java.io.Serializable;

public class R<T> implements Serializable {
    private Integer code;
    private String  msg;
    private T       data;

    public Integer getCode()       { return code; }
    public void    setCode(Integer code) { this.code = code; }
    public String  getMsg()        { return msg; }
    public void    setMsg(String msg)    { this.msg = msg; }
    public T       getData()       { return data; }
    public void    setData(T data) { this.data = data; }

    public static <T> R<T> ok()                          { return build(200, "success", null); }
    public static <T> R<T> ok(T data)                   { return build(200, "success", data); }
    public static <T> R<T> ok(String msg, T data)       { return build(200, msg, data); }
    public static <T> R<T> fail(String msg)              { return build(400, msg, null); }
    public static <T> R<T> fail(Integer code, String msg){ return build(code, msg, null); }

    private static <T> R<T> build(Integer code, String msg, T data) {
        R<T> r = new R<>();
        r.code = code; r.msg = msg; r.data = data;
        return r;
    }
}
