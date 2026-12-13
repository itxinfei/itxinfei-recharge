package com.itxinfei.recharge.schedule.conf;

import lombok.extern.slf4j.Slf4j;
import org.apache.shardingsphere.sharding.api.sharding.standard.PreciseShardingValue;
import org.apache.shardingsphere.sharding.api.sharding.standard.StandardShardingAlgorithm;

import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Properties;

/**
 * Created by 心飞*心飞为你飞.
 */
@Slf4j
public class ShardingAlgorithmMonth implements StandardShardingAlgorithm<Date> {

    private Properties props;

    /**
     * 执行分片策略
     * @param collection            所有候选表的集合--所有表的名称
     * @param preciseShardingValue  精确分片值-----任务的执行时间
     * @return                      路由匹配的表名称
     */
    @Override
    public String doSharding(Collection<String> collection, PreciseShardingValue<Date> preciseShardingValue) {
        String nodeName = null;
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_M");
            String format = simpleDateFormat.format(preciseShardingValue.getValue());
            for (String tableName : collection) {
                if (tableName.endsWith(format)) {
                    nodeName = tableName;
                    break;
                }
            }
        } catch (Exception e) {
            log.error("doSharding exception");
        }
        return nodeName;
    }

    @Override
    public Collection<String> doSharding(Collection<String> availableTargetNames,
                                         org.apache.shardingsphere.sharding.api.sharding.standard.RangeShardingValue<Date> rangeShardingValue) {
        return availableTargetNames;
    }

    @Override
    public void init(Properties props) {
        this.props = props;
    }

    @Override
    public String getType() {
        return "TASK_MONTH";
    }
}