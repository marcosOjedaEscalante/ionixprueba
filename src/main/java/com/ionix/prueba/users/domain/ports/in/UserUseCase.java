package com.ionix.prueba.users.domain.ports.in;

import java.util.List;
import java.util.Optional;

import com.ionix.prueba.users.domain.model.user.User;

public interface UserUseCase {

    public User createUser(User user);

    public List<User> getAllUsers();

    public Optional<User> getUserByEmail(String email);
    
    public void deleteUser(Long id);
    
}
