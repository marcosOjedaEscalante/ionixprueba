package com.ionix.prueba.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ionix.prueba.application.usecases.UserService;
import com.ionix.prueba.domain.ports.in.UserUseCase;
import com.ionix.prueba.domain.ports.out.UserRepositoryPort;

@Configuration
public class BeanConfiguration {

    @Bean
    public UserUseCase userUseCase(UserRepositoryPort userRepositoryPort) {
        
        return new UserService(userRepositoryPort);
        
    }
}
