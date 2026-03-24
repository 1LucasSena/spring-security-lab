package com.lucassena.spring_security_lab.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.lucassena.spring_security_lab.configs.TokenConfig;
import com.lucassena.spring_security_lab.dtos.requests.LoginRequest;
import com.lucassena.spring_security_lab.dtos.requests.RegisterUserRequest;
import com.lucassena.spring_security_lab.dtos.responses.LoginResponse;
import com.lucassena.spring_security_lab.dtos.responses.RegisterUserResponse;
import com.lucassena.spring_security_lab.entities.User;
import com.lucassena.spring_security_lab.repositories.UserRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; 
    private final AuthenticationManager authenticationManager;
    private final TokenConfig tokenConfig;
   
    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, 
                            AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.tokenConfig = tokenConfig;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(),
                                                                                                request.password());
        
        Authentication authentication = authenticationManager.authenticate(userAndPass);

        User user = (User) authentication.getPrincipal();
        String token = tokenConfig.generateToken(user);
        
        return ResponseEntity.ok(new LoginResponse(token));
    }
    
    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        User newUser = new User();
        newUser.setName(request.name());
        newUser.setEmail(request.email());
        
        newUser.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(newUser);
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RegisterUserResponse(newUser.getName(), newUser.getEmail()));
    }
}