package com.itxinfei.recharge.schedule;

import com.alibaba.fastjson.JSON;
import com.itxinfei.recharge.entity.Task;

import java.util.Date;

/**
 * Created by 心飞*心飞为你飞.
 */
public class TaskToJson {

    public static void main(String[] args) {
        Task task = new Task();
        task.setTaskType(1001);
        task.setPriority(1);
        task.setExecuteTime(new Date().getTime());
        System.out.println(JSON.toJSONString(task));
    }
}
