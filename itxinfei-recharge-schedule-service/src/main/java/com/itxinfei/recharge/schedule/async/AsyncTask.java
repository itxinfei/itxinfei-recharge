package com.itxinfei.recharge.schedule.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * Created by 心飞*心飞为你飞.
 */
@Component
public class AsyncTask {
    
    @Async("mythreadpool")
    public void asyncTask(){
        
        System.out.println("spring boot async task test " +
                Thread.currentThread().getName());
    }
}
