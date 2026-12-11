package com.itxinfei.recharge.job;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Created by 心飞*心飞为你飞.
 */
@SpringBootApplication
@EnableFeignClients(basePackages = {"com.itxinfei.recharge.feign"})
@EnableScheduling
public class JobApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobApplication.class,args);
    }
}
