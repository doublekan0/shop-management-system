
package com.yourname.shop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO для получения данных при регистрации.
public record RegisterRequest(

        // Электронная почта должна иметь правильный формат.
        @NotBlank
        @Email
        String email,

        // Пароль не должен быть короче 8 символов.
        @NotBlank
        @Size(min = 8, max = 100)
        String password,

        // Имя пользователя обязательно.
        @NotBlank
        String firstName,

        // Фамилия пользователя обязательна.
        @NotBlank
        String lastName,

        // Номер телефона.
        String phone
) {}
