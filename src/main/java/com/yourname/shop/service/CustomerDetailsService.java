
package com.yourname.shop.service;

import com.yourname.shop.entity.Customer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.yourname.shop.repository.CustomerRepository;

@Service
public class CustomerDetailsService implements UserDetailsService {

    private final CustomerRepository customerRepository;

    public CustomerDetailsService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Загружаем пользователя по email.
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Пользователь не найден: " + email
                        )
                );

        // Получаем роль пользователя из базы данных.
        String role = customer.getRole().name();

        // Передаём Spring Security данные пользователя и его роль.
        return User.builder()
                .username(customer.getEmail())
                .password(customer.getPassword())
                .roles(role)
                .build();
    }
}
