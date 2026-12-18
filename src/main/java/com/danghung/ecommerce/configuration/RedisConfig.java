package com.danghung.ecommerce.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisKeyValueAdapter;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;

@Configuration
@EnableRedisRepositories(
        basePackages = "com.danghung.ecommerce.repository",
        // Temporary local setup: don't connect to Redis just to start the expiry listener.
        // Redis-backed authentication and verification flows still require Redis when invoked.
        enableKeyspaceEvents = RedisKeyValueAdapter.EnableKeyspaceEvents.OFF
)
public class RedisConfig {
}
