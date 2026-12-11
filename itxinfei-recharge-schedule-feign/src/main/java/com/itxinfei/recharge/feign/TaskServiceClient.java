package com.itxinfei.recharge.feign;

import com.itxinfei.recharge.entity.ResponseMessage;
import com.itxinfei.recharge.entity.Task;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

/**
 * Created by 心飞*心飞为你飞.
 */
@FeignClient("schedule-service")
public interface TaskServiceClient {
    
    
    @PostMapping("/task/push")
    public ResponseMessage push(@RequestBody Task task);
    
    @GetMapping("/task/poll/{taskType}/{priority}")
    public ResponseMessage poll(@PathVariable("taskType") int type, @PathVariable("priority") int priority);
    
    @PostMapping("/task/cancel")
    public ResponseMessage cancel(@RequestParam("taskId")Long taskId);
    
    @GetMapping("/task/refresh")
    public ResponseMessage refresh();
}
