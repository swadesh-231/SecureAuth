package com.secureauth.dto;


public record RegisterResponse(
        Long id,
        String username,
        String email
) {
}
