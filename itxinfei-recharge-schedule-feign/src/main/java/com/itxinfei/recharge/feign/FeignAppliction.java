package com.itxinfei.recharge.feign;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Created by 心飞*心飞为你飞.
 */
// @SpringBootApplication
// @EnableFeignClients
public class FeignAppliction {
    
    public static void main(String[] args) {
        SpringApplication.run(FeignAppliction.class,args);
    }
}
