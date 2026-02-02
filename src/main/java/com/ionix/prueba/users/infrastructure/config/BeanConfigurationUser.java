package com.ionix.prueba.users.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ionix.prueba.users.application.usecases.UserService;
import com.ionix.prueba.users.domain.ports.in.UserUseCase;
import com.ionix.prueba.users.domain.ports.out.UserRepositoryPort;

@Configuration
public class BeanConfigurationUser {

    @Bean
    public UserUseCase userUseCase(UserRepositoryPort userRepositoryPort) {
        
        return new UserService(userRepositoryPort);
        
    }
}
