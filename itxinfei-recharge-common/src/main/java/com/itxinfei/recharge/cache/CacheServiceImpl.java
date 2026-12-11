/*
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://github.com/itxinfei/itxinfei-recharge
 * 描述：基于 StringRedisTemplate 的缓存实现
 */
package com.itxinfei.recharge.cache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.RedisCallback;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Collection;import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
public class CacheServiceImpl implements CacheService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public StringRedisTemplate getstringRedisTemplate() {
        return stringRedisTemplate;
    }

    @Override
    public void set(String key, String value) {
        stringRedisTemplate.opsForValue().set(key, value);
    }

    @Override
    public void setEx(String key, String value, long timeout, TimeUnit unit) {
        stringRedisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    @Override
    public String get(String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }

    @Override
    public boolean delete(String key) {
        return Boolean.TRUE.equals(stringRedisTemplate.delete(key));
    }

    @Override
    public long delete(Set<String> keys) {
        if (keys == null || keys.isEmpty()) {
            return 0L;
        }
        Long removed = stringRedisTemplate.delete(keys);
        return removed == null ? 0L : removed;
    }

    @Override
    public boolean exists(String key) {
        return Boolean.TRUE.equals(stringRedisTemplate.hasKey(key));
    }

    @Override
    public boolean expire(String key, long timeout, TimeUnit unit) {
        return Boolean.TRUE.equals(stringRedisTemplate.expire(key, timeout, unit));
    }

    @Override
    public Set<String> keys(String pattern) {
        Set<String> result = stringRedisTemplate.keys(pattern);
        return result == null ? new HashSet<>() : result;
    }

    @Override
    public Set<String> scan(String pattern) {
        return stringRedisTemplate.execute((RedisCallback<Set<String>>) connection -> {
            Set<String> result = new HashSet<>();
            ScanOptions options = ScanOptions.scanOptions().match(pattern).count(1000).build();
            Cursor<byte[]> cursor = connection.scan(options);
            try {
                while (cursor.hasNext()) {
                    result.add(new String(cursor.next(), StandardCharsets.UTF_8));
                }
            } catch (Exception e) {
                throw new IllegalStateException("scan " + pattern + " failed", e);
            } finally {
                try {
                    cursor.close();
                } catch (Exception ignored) {
                    // 关闭游标失败不影响已扫描结果
                }
            }
            return result;
        });
    }

    @Override
    public long incrBy(String key, long delta) {
        Long value = stringRedisTemplate.opsForValue().increment(key, delta);
        return value == null ? 0L : value;
    }

    @Override
    public void hPut(String key, String hashKey, String value) {
        stringRedisTemplate.opsForHash().put(key, hashKey, value);
    }

    @Override
    public void hPutAll(String key, Map<String, String> map) {
        stringRedisTemplate.opsForHash().putAll(key, map);
    }

    @Override
    public String hGet(String key, String hashKey) {
        Object value = stringRedisTemplate.opsForHash().get(key, hashKey);
        return value == null ? null : value.toString();
    }

    @Override
    public void lLeftPush(String key, String value) {
        stringRedisTemplate.opsForList().leftPush(key, value);
    }

    @Override
    public String lLeftPop(String key) {
        return stringRedisTemplate.opsForList().leftPop(key);
    }

    @Override
    public void lRightPush(String key, String value) {
        stringRedisTemplate.opsForList().rightPush(key, value);
    }

    @Override
    public String lRightPop(String key) {
        return stringRedisTemplate.opsForList().rightPop(key);
    }

    @Override
    public long lLen(String key) {
        Long size = stringRedisTemplate.opsForList().size(key);
        return size == null ? 0L : size;
    }

    @Override
    public long lRemove(String key, long count, String value) {
        Long removed = stringRedisTemplate.opsForList().remove(key, count, value);
        return removed == null ? 0L : removed;
    }

    @Override
    public boolean zAdd(String key, String value, double score) {
        return Boolean.TRUE.equals(stringRedisTemplate.opsForZSet().add(key, value, score));
    }

    @Override
    public boolean zAdd(String key, String value) {
        return zAdd(key, value, System.currentTimeMillis());
    }

    @Override
    public long zRemove(String key, String value) {
        Long removed = stringRedisTemplate.opsForZSet().remove(key, value);
        return removed == null ? 0L : removed;
    }

    @Override
    public Set<String> zRange(String key, long start, long end) {
        Set<String> result = stringRedisTemplate.opsForZSet().range(key, start, end);
        return result == null ? new HashSet<>() : result;
    }

    @Override
    public Set<String> zRangeAll(String key) {
        return zRange(key, 0, -1);
    }

    @Override
    public Set<String> zRangeByScore(String key, double min, double max) {
        Set<String> result = stringRedisTemplate.opsForZSet().rangeByScore(key, min, max);
        return result == null ? new HashSet<>() : result;
    }

    @Override
    public Set<String> zReverseRangeByScore(String key, double min, double max) {
        Set<String> result = stringRedisTemplate.opsForZSet().reverseRangeByScore(key, min, max);
        return result == null ? new HashSet<>() : result;
    }

    /**
     * 把一批任务一次性写入未来集合与待消费队列：按执行时间是否已到分派到 zSet 或 list。
     */
    @Override
    public void refreshWithPipeline(String futureKey, String topicKey, Collection<String> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return;
        }
        List<String> immediate = new ArrayList<>();
        for (String task : tasks) {
            stringRedisTemplate.opsForZSet().add(futureKey, task, System.currentTimeMillis());
            immediate.add(task);
        }
        if (!immediate.isEmpty()) {
            stringRedisTemplate.opsForList().leftPushAll(topicKey, immediate);
        }
    }
}