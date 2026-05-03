package org.practice.spring_config.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("local")
public class LocalConfig {
    @Bean
    public String localMessage(){
        return "Local bean loaded";
    }
}
