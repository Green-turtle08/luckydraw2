package com.greentortoise.luckydraw2.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterDTO(
    @NotBlank (message = "username should not be null")
    @Size (min = 4, max = 20, message = "username is too long")
    String username,
    @NotBlank (message = "password should not be null")
    @Size (min = 8, message = "password is too short")
    String password1,
    @NotBlank (message = "password should not be null")
    @Size (min = 8, message = "password is too short")
    String password2) {
}
