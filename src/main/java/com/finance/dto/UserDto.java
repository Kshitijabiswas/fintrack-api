package com.finance.dto;

public record UserDto(
        Long id,
        String username,
        String password,
        String name,
        String email

) {}
