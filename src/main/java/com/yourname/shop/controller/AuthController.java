
package com.yourname.shop.controller;

import com.yourname.shop.dto.CustomerDTO;
import com.yourname.shop.dto.LoginRequest;
import com.yourname.shop.dto.RegisterRequest;
import com.yourname.shop.entity.Customer;
import com.yourname.shop.mapper.CustomerMapper;
import com.yourname.shop.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Контроллер отвечает за регистрацию и авторизацию пользователей.
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    // Получаем сервис авторизации через конструктор.
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // POST /api/auth/register — регистрация пользователя.
    @PostMapping("/register")
    public ResponseEntity<CustomerDTO> register(
            @Valid @RequestBody RegisterRequest request) {

        Customer customer = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CustomerMapper.toDTO(customer));
    }

    // POST /api/auth/login — проверка данных пользователя.
    @PostMapping("/login")
    public ResponseEntity<CustomerDTO> login(
            @Valid @RequestBody LoginRequest request) {

        Customer customer = authService.login(request);

        return ResponseEntity.ok(CustomerMapper.toDTO(customer));
    }
}
