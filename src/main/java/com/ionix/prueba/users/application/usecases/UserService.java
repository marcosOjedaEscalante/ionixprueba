package com.ionix.prueba.users.application.usecases;

import java.util.List;
import java.util.Optional;

import com.ionix.prueba.users.domain.model.user.User;
import com.ionix.prueba.users.domain.ports.in.UserUseCase;
import com.ionix.prueba.users.domain.ports.out.UserRepositoryPort;

public class UserService implements UserUseCase {
    
    private final UserRepositoryPort userRepositoryPort;

    public UserService(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User createUser(User user) {
        if(userRepositoryPort.existsByEmail(user.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        return userRepositoryPort.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepositoryPort.findAll();
    }

    @Override
    public Optional<User> getUserByEmail(String email) {
        return userRepositoryPort.findByEmail(email);
    }

    @Override
    public void deleteUser(Long id) {
        userRepositoryPort.deleteById(id);
    }

}
