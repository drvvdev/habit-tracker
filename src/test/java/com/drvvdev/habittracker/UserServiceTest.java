package com.drvvdev.habittracker;
import com.drvvdev.habittracker.entity.User;
import com.drvvdev.habittracker.dto.AuthRequest;
import com.drvvdev.habittracker.repository.UserRepository;
import com.drvvdev.habittracker.service.UserService;
import io.jsonwebtoken.security.Password;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

public class UserServiceTest {
    @Test
    public void successfulRegistration() {
       UserRepository userRepository =  Mockito.mock(UserRepository.class);
        UserService userService = new UserService(userRepository);
        Mockito.when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        AuthRequest authRequest = new AuthRequest();
        authRequest.setEmail("test@example.com");
        authRequest.setPassword("Test12345");
        authRequest.setUsername("testuser");
        userService.register(authRequest);
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
        Mockito.verify(userRepository).save(captor.capture());
        User saveduser = captor.getValue();
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        Assertions.assertTrue(bCryptPasswordEncoder.matches("Test12345", saveduser.getPassword()));

    }
    @Test
    public void duplicateUsernameTest() {
        UserRepository userRepository =  Mockito.mock(UserRepository.class);
        UserService userService = new UserService(userRepository);
        User user = new User();
        Mockito.when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        AuthRequest authRequest = new AuthRequest();
        authRequest.setUsername("testuser");
        Assertions.assertThrows(IllegalArgumentException.class , ()  -> userService.register(authRequest));
        Mockito.verify(userRepository,Mockito.never()).save(Mockito.any());
    }
    @Test
    public void successfulLoginTest() {
        UserRepository userRepository = Mockito.mock(UserRepository.class);
        UserService userService = new UserService(userRepository);
        User user = new User();
        user.setUsername("testuser");
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        user.setPassword(bCryptPasswordEncoder.encode("Test12345"));
        Mockito.when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        AuthRequest authRequest = new AuthRequest();
        authRequest.setPassword("Test12345");
        authRequest.setEmail("test@example.com");
        authRequest.setUsername("testuser");
        User result = userService.login(authRequest);
        Assertions.assertEquals("testuser", result.getUsername());
    }
    @Test
    public void wrongPasswordTest() {
        UserRepository userRepository = Mockito.mock(UserRepository.class);
        UserService userService = new UserService(userRepository);
        User user = new User();
        user.setUsername("testuser");
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        user.setPassword(bCryptPasswordEncoder.encode("Test12345"));
        Mockito.when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        AuthRequest authRequest = new AuthRequest();
        authRequest.setPassword("ог буда питух");
        authRequest.setEmail("test@example.com");
        authRequest.setUsername("testuser");
        Assertions.assertThrows(ResponseStatusException.class, () -> userService.login(authRequest));
    }

    }


