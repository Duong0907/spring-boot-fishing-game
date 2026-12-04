package com.duong.fishing.shared.config;

import java.util.random.RandomGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public RandomGenerator defaultRandomGenerator() {
        return RandomGenerator.getDefault();
    }
}
