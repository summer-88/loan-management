package com.lipalater.loan.config;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lipalater.loan.domain.common.constant.CacheName;
import java.time.Duration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext.SerializationPair;
import tools.jackson.databind.SerializationFeature;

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
        .withCacheConfiguration(CacheName.USER,
            RedisCacheConfiguration.defaultCacheConfig().entryTtl(Duration.ofDays(1)))
        .transactionAware()
        .build();
  }

  /**
   * Creates a RedisCacheConfiguration bean.
   *
   * @return a RedisCacheConfiguration with a TTL of 60 minutes, no caching of null values, and
   * values serialized with GenericJacksonJsonRedisSerializer
   */
  @Bean
  public RedisCacheConfiguration cacheConfiguration() {
    GenericJacksonJsonRedisSerializer valueSerializer = GenericJacksonJsonRedisSerializer.builder()
        // 非 final 类型写入 @class 类型标识，与迁移前的缓存内容结构保持一致
        .enableUnsafeDefaultTyping()
        .customize(mapper -> mapper
            .changeDefaultVisibility(visibility -> visibility
                .withFieldVisibility(JsonAutoDetect.Visibility.ANY)
                .withGetterVisibility(JsonAutoDetect.Visibility.ANY)
                .withIsGetterVisibility(JsonAutoDetect.Visibility.ANY)
                .withSetterVisibility(JsonAutoDetect.Visibility.ANY))
            .changeDefaultPropertyInclusion(
                inclusion -> inclusion.withValueInclusion(JsonInclude.Include.NON_NULL))
            .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false))
        .build();

    return RedisCacheConfiguration.defaultCacheConfig()
        .entryTtl(Duration.ofDays(0))
        .disableCachingNullValues()
        .prefixCacheNameWith("loan-management-system:")
        .serializeValuesWith(SerializationPair.fromSerializer(valueSerializer));
  }

}
