package com.ionix.prueba.search.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import com.ionix.prueba.search.application.usecase.ExternalSearchService;
import com.ionix.prueba.search.domain.ports.in.ExternalSerchUseCase;
import com.ionix.prueba.search.domain.ports.out.ExternalServicePort;

@Configuration
public class BeanConfigurationSearch {

    @Bean
    public ExternalSerchUseCase externalSearchUseCase(ExternalServicePort externalServicePort) {
        return new ExternalSearchService(externalServicePort);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

}
