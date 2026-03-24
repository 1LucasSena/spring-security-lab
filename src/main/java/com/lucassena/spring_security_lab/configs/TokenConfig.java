package com.lucassena.spring_security_lab.configs;

import java.time.Instant;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.lucassena.spring_security_lab.entities.User;

@Component
public class TokenConfig {
    
    private String secret = "secret";




    public String generateToken(User user) {

        Algorithm algorithm = Algorithm.HMAC256(secret);
        
        return JWT.create()
                .withClaim("userId", user.getId())
                .withSubject(user.getUsername())
                .withExpiresAt(Instant.now().plusSeconds(86400))
                .withIssuedAt(Instant.now())
                .sign(algorithm);
    }
}
