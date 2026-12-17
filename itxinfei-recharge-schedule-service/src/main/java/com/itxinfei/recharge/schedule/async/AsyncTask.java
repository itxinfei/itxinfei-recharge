package com.itxinfei.recharge.schedule.async;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * Created by 心飞*心飞为你飞.
 */
@Component
public class AsyncTask {
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(AsyncTask.class);

    @Async("mythreadpool")
    public void asyncTask(){
        log.info("spring boot async task test {}", Thread.currentThread().getName());
    }
}
