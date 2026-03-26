package com.lucassena.spring_security_lab.configs;

import java.util.List;

import lombok.Builder;

@Builder
public record JWTUserData(Long userId, String email, List<String> roles) {
}
