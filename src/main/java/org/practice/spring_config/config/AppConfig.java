package org.practice.spring_config.config;

import org.practice.spring_config.service.SampleService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public SampleService sampleService(){
        return new SampleService();
    }
}
