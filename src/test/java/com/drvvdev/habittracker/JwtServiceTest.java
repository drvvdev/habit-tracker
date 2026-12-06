package com.drvvdev.habittracker;

import com.drvvdev.habittracker.service.JwtService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JwtServiceTest {

    @Test
    public void generateAndExtractUsernameTest() {
        JwtService jwtService = new JwtService("MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=");
        String token = jwtService.generateToken("testuser");
        String username = jwtService.extractUsername(token);
        Assertions.assertEquals("testuser", username);
    }

    @Test
    public void eslitokenxuita() {
        JwtService jwtService = new JwtService("MDEyMzQ1Njc4OWFiY2RlZjAxMjM0NTY3ODlhYmNkZWY=");
        String token = jwtService.generateToken("testuser");
        JwtService jwtServicefake = new JwtService("MDEyMzQ1Njc4OWFiY2RlZjASPERMATY3ODlhYmNkZWY=");

        Assertions.assertThrows(io.jsonwebtoken.security.SignatureException.class,() -> jwtServicefake.extractUsername(token));

    }
}


