package com.ionix.prueba.domain.ports.out.userrepositoryport;

import java.util.List;
import java.util.Optional;

import com.ionix.prueba.domain.model.user.User;

public interface UserRepositoryPort {
    
    User save(User user);

    List<User> findAll();

    Optional<User> findByEmail(String email);

    void deleteById(Long id);

    boolean existsByEmail(String email);
    
}
