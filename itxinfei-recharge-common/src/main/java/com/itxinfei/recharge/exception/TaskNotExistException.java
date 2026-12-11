/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：任务不存在异常，取消或拉取任务时任务已被删除会抛出
 */
package com.itxinfei.recharge.exception;

public class TaskNotExistException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TaskNotExistException(String message) {
        super(message);
    }

    public TaskNotExistException(String message, Throwable cause) {
        super(message, cause);
    }

    public TaskNotExistException(Throwable cause) {
        super(cause);
    }
}