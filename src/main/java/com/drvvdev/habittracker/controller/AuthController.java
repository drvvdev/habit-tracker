package com.drvvdev.habittracker.controller;
import com.drvvdev.habittracker.dto.AuthRequest;
import com.drvvdev.habittracker.repository.UserRepository;
import com.drvvdev.habittracker.service.JwtService;
import com.drvvdev.habittracker.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import com.drvvdev.habittracker.dto.AuthResponse;
import com.drvvdev.habittracker.entity.User;
import com.drvvdev.habittracker.service.JwtService;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;
    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")

    public ResponseEntity<Void> register   (@Valid @RequestBody AuthRequest request) {
        userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        User user = userService.login(request);
        String token = jwtService.generateToken(user.getUsername());
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUsername(user.getUsername());
        return ResponseEntity.ok(response);
    }

}
