
package com.yourname.shop.service;

import com.yourname.shop.dto.LoginRequest;
import com.yourname.shop.dto.RegisterRequest;
import com.yourname.shop.entity.Customer;
import com.yourname.shop.entity.UserRole;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.yourname.shop.repository.CustomerRepository;
import java.time.LocalDateTime;

@Service
public class AuthService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Регистрация нового пользователя.
    public Customer register(RegisterRequest request) {

        // Проверяем, существует ли пользователь с таким email.
        if (customerRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException(
                    "Пользователь с таким email уже существует"
            );
        }

        Customer customer = new Customer();

        customer.setEmail(request.email());

        // Сохраняем пароль в зашифрованном виде.
        customer.setPassword(
                passwordEncoder.encode(request.password())
        );

        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setPhone(request.phone());
        customer.setCreatedAt(LocalDateTime.now());

        // Каждый новый пользователь автоматически получает USER.
        customer.setRole(UserRole.USER);

        return customerRepository.save(customer);
    }

    // Авторизация пользователя.
    public Customer login(LoginRequest request) {

        Customer customer = customerRepository
                .findByEmail(request.email())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Неверный email или пароль"
                        )
                );

        // Проверяем введённый пароль.
        if (!passwordEncoder.matches(
                request.password(),
                customer.getPassword())) {

            throw new IllegalArgumentException(
                    "Неверный email или пароль"
            );
        }

        return customer;
    }
}
