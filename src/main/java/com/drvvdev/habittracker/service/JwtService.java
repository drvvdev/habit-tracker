package com.drvvdev.habittracker.service;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Base64;
import io.jsonwebtoken.Jwts;
import java.util.Date;

@Service
public class JwtService {
private final String secret;
    public JwtService(@Value("${jwt.secret}") String secret) {
        this.secret = secret;
    }
private SecretKey getSigningKey() {
       byte[] decodKey =  Base64.getDecoder().decode(secret);
       return Keys.hmacShaKeyFor(decodKey);
}
public String generateToken(String username) {
     return Jwts.builder().subject(username).issuedAt(new Date())
             .expiration(new Date((System.currentTimeMillis() + 86_400_000L)))
             .signWith(getSigningKey()).compact();
    }
    public String extractUsername(String token) {
     return Jwts.parser().verifyWith(getSigningKey())
             .build().parseSignedClaims(token).getPayload().getSubject();

    }
}
