/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：统一响应报文，调度服务对外接口的返回结构
 */
package com.itxinfei.recharge.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class ResponseMessage<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 0 表示成功，其余为业务错误码 */
    private int code;

    /** 提示信息 */
    private String message;

    /** 业务数据 */
    private T data;

    public ResponseMessage() {
    }

    public ResponseMessage(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public static <T> ResponseMessage<T> ok() {
        return new ResponseMessage<>(0, "ok", null);
    }

    public static <T> ResponseMessage<T> ok(T data) {
        return new ResponseMessage<>(0, "ok", data);
    }

    public static <T> ResponseMessage<T> ok(String message, T data) {
        return new ResponseMessage<>(0, message, data);
    }

    public static <T> ResponseMessage<T> error(String message) {
        return new ResponseMessage<>(-1, message, null);
    }

    public static <T> ResponseMessage<T> error(int code, String message) {
        return new ResponseMessage<>(code, message, null);
    }
}