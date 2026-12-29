package com.greentortoise.luckydraw2.DTO;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
    @NotBlank (message = "username is null")
    String username,
    @NotBlank (message = "password is null")
    String password) {}
