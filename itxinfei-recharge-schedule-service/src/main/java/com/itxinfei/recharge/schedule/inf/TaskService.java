package com.itxinfei.recharge.schedule.inf;

import com.itxinfei.recharge.entity.Task;
import com.itxinfei.recharge.exception.ScheduleSystemException;
import com.itxinfei.recharge.exception.TaskNotExistException;

/**
 * Created by 心飞*心飞为你飞.
 */
public interface TaskService {

    /**
     * 添加任务接口
     * @param task  任务对象
     * @return      任务的id
     * @throws ScheduleSystemException
     */
    public long addTask(Task task) throws ScheduleSystemException;


    /**
     * 根据任务id取消任务
     * @param taskId   任务id
     * @return          是否取消成功
     * @throws TaskNotExistException
     */
    public boolean cancelTask(long taskId) throws TaskNotExistException;

    /**
     * 获取可执行的任务数量
     * @return
     */
    public long size(int type,int priority);

    /**
     * 拉取任务
     * @return
     * @throws TaskNotExistException
     */
    public Task poll(int type,int priority) throws TaskNotExistException;


    public void refresh();
}
