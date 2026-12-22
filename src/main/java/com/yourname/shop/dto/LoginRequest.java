
package com.yourname.shop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// DTO для получения данных при авторизации.
public record LoginRequest(

        // Электронная почта пользователя.
        @NotBlank
        @Email
        String email,

        // Пароль пользователя.
        @NotBlank
        String password
) {}
