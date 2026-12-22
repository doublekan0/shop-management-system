
package com.yourname.shop.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

// Основная конфигурация безопасности приложения.
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                // Отключаем CSRF для нашего REST API.
                .csrf(csrf -> csrf.disable())

                // Настраиваем доступ к запросам.
                .authorizeHttpRequests(auth -> auth

                        // Регистрация и вход доступны без авторизации.
                        .requestMatchers("/api/auth/**").permitAll()

                        // Остальные запросы требуют авторизации.
                        .anyRequest().authenticated()
                )

                // Используем HTTP Basic.
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // Кодирование паролей с помощью BCrypt.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
