/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：调度系统异常，缓存或数据库操作失败时抛出
 */
package com.itxinfei.recharge.exception;

public class ScheduleSystemException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ScheduleSystemException(String message) {
        super(message);
    }

    public ScheduleSystemException(String message, Throwable cause) {
        super(message, cause);
    }

    public ScheduleSystemException(Throwable cause) {
        super(cause);
    }
}