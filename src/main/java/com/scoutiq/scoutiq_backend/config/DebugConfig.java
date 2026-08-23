package com.scoutiq.scoutiq_backend.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class DebugConfig {

    @Bean
    public CommandLineRunner debugRedisConfig(Environment env) {
        return args -> {
            System.out.println("=== REDIS DEBUG ===");
            System.out.println("Active profiles: " + String.join(",", env.getActiveProfiles()));
            System.out.println("spring.data.redis.host = " + env.getProperty("spring.data.redis.host"));
            System.out.println("spring.data.redis.port = " + env.getProperty("spring.data.redis.port"));
            System.out.println("spring.data.redis.ssl.enabled = " + env.getProperty("spring.data.redis.ssl.enabled"));
            System.out.println("REDIS_HOST env var = " + System.getenv("REDIS_HOST"));
            System.out.println("=== END DEBUG ===");
        };
    }
}