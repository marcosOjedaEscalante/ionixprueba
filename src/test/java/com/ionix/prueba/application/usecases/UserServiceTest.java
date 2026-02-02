package com.ionix.prueba.application.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

// Imports para Aserciones (JUnit 5)
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Imports para Mockito (Verificaciones y Matchers)
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;

import com.ionix.prueba.domain.model.user.User;
import com.ionix.prueba.domain.ports.out.UserRepositoryPort;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepositoryPort userRepositoryPort;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUserSuccessfully() {
        
        User user = new User(null, "Juan", "jdoe", "juan@mail.com", "12345");
        when(userRepositoryPort.existsByEmail(anyString())).thenReturn(false);
        when(userRepositoryPort.save(any(User.class))).thenReturn(user);

        User result = userService.createUser(user);

        assertNotNull(result);
        verify(userRepositoryPort).save(user);

    }

    @Test
    void shouldThrowExceptionWhenEmailExists() {

        User user = new User(null, "Juan", "jdoe", "juan@mail.com", "12345");
        when(userRepositoryPort.existsByEmail("juan@mail.com")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> userService.createUser(user));
        verify(userRepositoryPort, never()).save(any());
        
    }

    @Test
    void shouldReturnUserWhenEmailExists() {

        String email = "test@mail.com";
        User expectedUser = new User(1L, "Test", "tester", email, "999");
        when(userRepositoryPort.findByEmail(email)).thenReturn(Optional.of(expectedUser));

        Optional<User> result = userService.getUserByEmail(email);

        assertTrue(result.isPresent());
        assertEquals(email, result.get().getEmail());
    }

    @Test
    void shouldReturnEmptyWhenEmailDoesNotExist() {

        when(userRepositoryPort.findByEmail(anyString())).thenReturn(Optional.empty());

        Optional<User> result = userService.getUserByEmail("notfound@mail.com");

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldReturnAllUsers() {
        // Given
        when(userRepositoryPort.findAll()).thenReturn(List.of(
                new User(1L, "User1", "u1", "u1@mail.com", "111"),
                new User(2L, "User2", "u2", "u2@mail.com", "222")
        ));

        List<User> result = userService.getAllUsers();

        assertEquals(2, result.size());
        verify(userRepositoryPort, times(1)).findAll();
    }

    @Test
    void shouldDeleteUserSuccessfully() {
        
        Long userId = 1L;
        doNothing().when(userRepositoryPort).deleteById(userId);

        userService.deleteUser(userId);

        verify(userRepositoryPort, times(1)).deleteById(userId);
    }

}
