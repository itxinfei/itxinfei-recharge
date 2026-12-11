package com.itxinfei.recharge.schedule.conf;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Created by 心飞*心飞为你飞.
 */
@Data
@ConfigurationProperties(prefix = "itxinfei-recharge")
@Component
public class SystemParams {
    
    private Integer preLoad;
}
