/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：充值调度公共常量，含 Redis 键前缀、选主路径与任务状态码
 */
package com.itxinfei.recharge.entity;

public class Constants {

    private Constants() {
    }

    /** 未来数据集合键前缀 */
    public static final String FUTURE = "future_";

    /** 待消费队列键前缀 */
    public static final String TOPIC = "topic_";

    /** 数据库全量缓存键（预留） */
    public static final String DBCACHE = "dbcache";

    /** 下次预加载时间键 */
    public static final String nextScheduleTime = "nextScheduleTime";

    /** 调度服务选主路径 */
    public static final String schedule_leaderPath = "/schedule/leader";

    /** 扫描服务选主路径 */
    public static final String job_leaderPath = "/job/leader";

    /** 任务状态：已调度 */
    public static final int SCHEDULED = 1;

    /** 任务状态：已执行 */
    public static final int EXECUTED = 2;

    /** 任务状态：已取消 */
    public static final int CANCELLED = 3;
}