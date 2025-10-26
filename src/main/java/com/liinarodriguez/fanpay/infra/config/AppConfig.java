package com.liinarodriguez.fanpay.infra.config;

import com.liinarodriguez.fanpay.domain.service.TokenCalculator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public TokenCalculator tokenCalculator() {
        return new TokenCalculator();
    }
}
