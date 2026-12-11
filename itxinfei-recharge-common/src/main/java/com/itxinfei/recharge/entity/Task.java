/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：调度任务实体，任务类型 + 优先级 + 参数 + 执行时间
 */
package com.itxinfei.recharge.entity;

import lombok.Data;

import java.io.Serializable;

@Data
public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 任务ID */
    private long taskId;

    /** 任务类型，如 1001 充值、2003 对账 */
    private int taskType;

    /** 任务参数，业务自定义字节内容 */
    private byte[] parameters;

    /** 优先级，数字越小越优先 */
    private int priority;

    /** 执行时间戳（毫秒） */
    private long executeTime;
}