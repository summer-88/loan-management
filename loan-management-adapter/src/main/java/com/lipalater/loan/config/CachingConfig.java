package com.lipalater.loan.config;

import com.lipalater.loan.domain.common.constant.CacheName;
import java.time.Duration;
import org.springframework.boot.autoconfigure.cache.RedisCacheManagerBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;

/**
 * Configuration class for Redis caching.
 */
@Configuration
public class CachingConfig {

  /**
   * Creates a RedisCacheManager bean.
   *
   * @param connectionFactory the RedisConnectionFactory to use
   * @return a RedisCacheManager
   */
  @Bean
  public RedisCacheManager cacheManager(LettuceConnectionFactory connectionFactory) {
    return RedisCacheManager.builder(connectionFactory)
        .cacheDefaults(cacheConfiguration())
        .transactionAware()
        .build();
  }

  /**
   * Creates a RedisCacheConfiguration bean.
   *
   * @return a RedisCacheConfiguration with a TTL of 60 minutes, no caching of null values, and
   * values serialized with GenericJackson2JsonRedisSerializer
   */
  @Bean
  public RedisCacheConfiguration cacheConfiguration() {
    return RedisCacheConfiguration.defaultCacheConfig()
        .entryTtl(Duration.ofDays(1))
        .disableCachingNullValues()
        .prefixCacheNameWith("loan-management-system:")
        .serializeValuesWith(
            SerializationPair.fromSerializer(new GenericJackson2JsonRedisSerializer()));
  }

  /**
   * Creates a RedisCacheManagerBuilderCustomizer bean.
   *
   * @return a RedisCacheManagerBuilderCustomizer that customizes the cache configuration for
   * "itemCache" and "customerCache"
   */
  @Bean
  public RedisCacheManagerBuilderCustomizer redisCacheManagerBuilderCustomizer() {
    return builder -> builder
        .withCacheConfiguration(CacheName.USER,
            RedisCacheConfiguration.defaultCacheConfig().entryTtl(Duration.ofDays(1)));
  }
}
