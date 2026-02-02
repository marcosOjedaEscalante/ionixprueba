package com.ionix.prueba.domain.ports.in.userusecase;

import java.util.List;
import java.util.Optional;

import com.ionix.prueba.domain.model.user.User;

public interface UserUseCase {

    User createUser(User user);

    List<User> getAllUsers();

    Optional<User> getUserByEmail(String email);
    
    void deleteUser(Long id);
    
}
