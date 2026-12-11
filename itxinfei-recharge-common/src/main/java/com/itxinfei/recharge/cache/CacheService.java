/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：Redis 缓存操作门面，调度服务只依赖本接口
 */
package com.itxinfei.recharge.cache;

import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.Collection;import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public interface CacheService {

    StringRedisTemplate getstringRedisTemplate();

    void set(String key, String value);

    void setEx(String key, String value, long timeout, TimeUnit unit);

    String get(String key);

    boolean delete(String key);

    long delete(Set<String> keys);

    boolean exists(String key);

    boolean expire(String key, long timeout, TimeUnit unit);

    Set<String> keys(String pattern);

    Set<String> scan(String pattern);

    long incrBy(String key, long delta);

    void hPut(String key, String hashKey, String value);

    void hPutAll(String key, Map<String, String> map);

    String hGet(String key, String hashKey);

    void lLeftPush(String key, String value);

    String lLeftPop(String key);

    void lRightPush(String key, String value);

    String lRightPop(String key);

    long lLen(String key);

    long lRemove(String key, long count, String value);

    boolean zAdd(String key, String value, double score);

    boolean zAdd(String key, String value);

    long zRemove(String key, String value);

    Set<String> zRange(String key, long start, long end);

    Set<String> zRangeAll(String key);

    Set<String> zRangeByScore(String key, double min, double max);

    Set<String> zReverseRangeByScore(String key, double min, double max);

    void refreshWithPipeline(String futureKey, String topicKey, Collection<String> tasks);
}