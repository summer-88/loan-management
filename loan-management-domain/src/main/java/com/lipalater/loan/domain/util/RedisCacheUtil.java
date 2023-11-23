package com.lipalater.loan.domain.util;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

/**
 * Utility class for managing Redis cache operations.
 */
@Component
public class RedisCacheUtil {

    private final RedisTemplate<String, Object> redisTemplate;

    /**
     * Constructor for RedisCacheUtil.
     * @param redisTemplate the RedisTemplate to be used for Redis operations.
     */
    public RedisCacheUtil(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * Set a key's time to live in seconds.
     * @param key the key to set.
     * @param time the time to live in seconds.
     * @return true if the timeout was set successfully, false otherwise.
     */
    public boolean expire(String key, Long time) {
      return Boolean.TRUE.equals(redisTemplate.expire(getKey(key), time, TimeUnit.SECONDS));
    }

    /**
     * Get the time to live for a key in seconds.
     * @param key the key to check.
     * @return the time to live in seconds, or null if the key does not exist or does not have a timeout.
     */
    public Long getExpire(String key) {
        return redisTemplate.getExpire(getKey(key), TimeUnit.SECONDS);
    }

    /**
     * Check if a key exists in Redis.
     * @param key the key to check.
     * @return true if the key exists, false otherwise.
     */
    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(getKey(key)));
    }

    /**
     * Delete one or more keys from Redis.
     * @param key the keys to delete.
     */
    public void del(String... key) {
        redisTemplate.delete(Arrays.stream(key).map(this::getKey).toList());
    }

    // ============================String=============================

    /**
     * Get the value of a key.
     * @param key the key to get.
     * @return the value of the key, or null if the key does not exist.
     */
    public <T> T get(String key) {
        return key == null ? null : (T) redisTemplate.opsForValue().get(getKey(key));
    }

    /**
     * Set the value of a key.
     * @param key the key to set.
     * @param value the value to set.
     */
    public void set(String key, Object value) {
        redisTemplate.opsForValue().set(getKey(key), value);
    }

    /**
     * Set the value and expiration of a key.
     * @param key the key to set.
     * @param value the value to set.
     * @param time the time to live in seconds.
     */
    public void set(String key, Object value, Long time) {
        redisTemplate.opsForValue().set(getKey(key), value, time, TimeUnit.SECONDS);
    }

    /**
     * Increment the integer value of a key by a certain amount.
     * @param key the key to increment.
     * @param delta the amount to increment by.
     * @return the new value of the key.
     */
    public Long increment(String key, Long delta) {
        return redisTemplate.opsForValue().increment(getKey(key), delta);
    }

    // ================================Hash=================================

    /**
     * Get the value of a hash field.
     * @param key the key of the hash.
     * @param item the field to get.
     * @return the value of the field, or null if the field does not exist.
     */
    public Object hget(String key, String item) {
        return redisTemplate.opsForHash().get(getKey(key), item);
    }

    /**
     * Get all the fields and values in a hash.
     * @param key the key of the hash.
     * @return a map of fields and their values.
     */
    public Map<Object, Object> hmget(String key) {
        return redisTemplate.opsForHash().entries(getKey(key));
    }

    /**
     * Set multiple hash fields to multiple values.
     * @param key the key of the hash.
     * @param map the fields and values to set.
     */
    public void hmset(String key, Map<String, Object> map) {
        redisTemplate.opsForHash().putAll(getKey(key), map);
    }

    /**
     * Set multiple hash fields to multiple values and set the expiration of the key.
     * @param key the key of the hash.
     * @param map the fields and values to set.
     * @param time the time to live in seconds.
     * @return true if the timeout was set successfully, false otherwise.
     */
    public boolean hmset(String key, Map<String, Object> map, Long time) {
        this.hmset(key, map);
        return this.expire(key, time);
    }

    /**
     * Set the value of a hash field.
     * @param key the key of the hash.
     * @param item the field to set.
     * @param value the value to set.
     */
    public void hset(String key, String item, Object value) {
        redisTemplate.opsForHash().put(getKey(key), item, value);
    }

    /**
     * Set the value of a hash field and the expiration of the key.
     * @param key the key of the hash.
     * @param item the field to set.
     * @param value the value to set.
     * @param time the time to live in seconds.
     * @return true if the timeout was set successfully, false otherwise.
     */
    public boolean hset(String key, String item, Object value, Long time) {
        this.hset(key, item, value);
        return this.expire(key, time);
    }

    /**
     * Delete one or more hash fields.
     * @param key the key of the hash.
     * @param item the fields to delete.
     */
    public void hdel(String key, Object... item) {
        redisTemplate.opsForHash().delete(getKey(key), item);
    }

    /**
     * Check if a hash field exists.
     * @param key the key of the hash.
     * @param item the field to check.
     * @return true if the field exists, false otherwise.
     */
    public boolean hHasKey(String key, String item) {
        return redisTemplate.opsForHash().hasKey(getKey(key), item);
    }

    /**
     * Increment the integer value of a hash field by a certain amount.
     * @param key the key of the hash.
     * @param item the field to increment.
     * @param by the amount to increment by.
     * @return the new value of the field.
     */
    public double hincr(String key, String item, double by) {
        return redisTemplate.opsForHash().increment(getKey(key), item, by);
    }

    /**
     * Decrement the integer value of a hash field by a certain amount.
     * @param key the key of the hash.
     * @param item the field to decrement.
     * @param by the amount to decrement by.
     * @return the new value of the field.
     */
    public double hdecr(String key, String item, double by) {
        return redisTemplate.opsForHash().increment(getKey(key), item, -by);
    }

    // ============================Set=============================

    /**
     * Get all the members in a set.
     * @param key the key of the set.
     * @return a set of all the members in the set.
     */
    public Set<Object> sGet(String key) {
        return redisTemplate.opsForSet().members(getKey(key));
    }

    /**
     * Check if a member is in a set.
     * @param key the key of the set.
     * @param value the member to check.
     * @return true if the member is in the set, false otherwise.
     */
    public boolean sHasKey(String key, Object value) {
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(getKey(key), value));
    }

    /**
     * Add one or more members to a set.
     * @param key the key of the set.
     * @param values the members to add.
     * @return the number of members that were added to the set, not including all the members already present in the set.
     */
    public Long sSet(String key, Object... values) {
        return redisTemplate.opsForSet().add(getKey(key), values);
    }

    /**
     * Add one or more members to a set and set the expiration of the key.
     * @param key the key of the set.
     * @param time the time to live in seconds.
     * @param values the members to add.
     * @return the number of members that were added to the set, not including all the members already present in the set.
     */
    public Long sSetAndTime(String key, Long time, Object... values) {
        Long count = this.sSet(key, values);
        this.expire(key, time);
        return count;
    }

    /**
     * Get the number of members in a set.
     * @param key the key of the set.
     * @return the number of members in the set.
     */
    public Long sGetSetSize(String key) {
        return redisTemplate.opsForSet().size(getKey(key));
    }

    /**
     * Remove one or more members from a set.
     * @param key the key of the set.
     * @param values the members to remove.
     * @return the number of members that were removed from the set.
     */
    public Long setRemove(String key, Object... values) {
        return redisTemplate.opsForSet().remove(getKey(key), values);
    }

    // ===============================List=================================

    /**
     * Get a range of elements from a list.
     * @param key the key of the list.
     * @param start the start index.
     * @param end the end index.
     * @return a list of elements in the specified range.
     */
    public List<Object> lGet(String key, Long start, Long end) {
        return redisTemplate.opsForList().range(getKey(key), start, end);
    }

    /**
     * Get the length of a list.
     * @param key the key of the list.
     * @return the length of the list.
     */
    public Long lGetListSize(String key) {
        return redisTemplate.opsForList().size(getKey(key));
    }

    /**
     * Get an element from a list by its index.
     * @param key the key of the list.
     * @param index the index of the element.
     * @return the element at the specified index, or null if the index is out of range.
     */
    public Object lGetIndex(String key, Long index) {
        return redisTemplate.opsForList().index(getKey(key), index);
    }

    /**
     * Append an element to a list.
     * @param key the key of the list.
     * @param value the element to append.
     * @return the new length of the list.
     */
    public Long lSet(String key, Object value) {
        return redisTemplate.opsForList().rightPush(getKey(key), value);
    }

    /**
     * Append an element to a list and set the expiration of the key.
     * @param key the key of the list.
     * @param value the element to append.
     * @param time the time to live in seconds.
     * @return the new length of the list.
     */
    public Long lSet(String key, Object value, Long time) {
        Long count = this.lSet(key, value, time);
        this.expire(key, time);
        return count;
    }

    /**
     * Append multiple elements to a list.
     * @param key the key of the list.
     * @param value the elements to append.
     * @return the new length of the list.
     */
    public Long lSet(String key, List<Object> value) {
        return redisTemplate.opsForList().rightPushAll(getKey(key), value);
    }

    /**
     * Append multiple elements to a list and set the expiration of the key.
     * @param key the key of the list.
     * @param value the elements to append.
     * @param time the time to live in seconds.
     * @return the new length of the list.
     */
    public Long lSet(String key, List<Object> value, Long time) {
        Long count = this.lSet(key, value);
        this.expire(key, time);
        return count;
    }

    /**
     * Set the value of an element in a list by its index.
     * @param key the key of the list.
     * @param index the index of the element.
     * @param value the new value.
     */
    public void lUpdateIndex(String key, Long index, Object value) {
        redisTemplate.opsForList().set(getKey(key), index, value);
    }

    /**
     * Remove elements from a list.
     * @param key the key of the list.
     * @param count the number of elements to remove.
     * @param value the element to remove.
     * @return the number of elements removed.
     */
    public Long lRemove(String key, Long count, Object value) {
        return redisTemplate.opsForList().remove(getKey(key), count, value);
    }

    /**
     * Get all the keys matching a pattern.
     * @param patternKey the pattern to match.
     * @return a set of keys matching the pattern.
     */
    public Set<String> keys(String patternKey) {
        return redisTemplate.keys(patternKey);
    }

    /**
     * Get the actual key to be used for Redis operations.
     * @param key the original key.
     * @return the actual key.
     */
    private String getKey(String key) {
        // TODO 要考虑多租户
        return String.format("%s", key);
    }
}