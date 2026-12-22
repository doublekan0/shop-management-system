
package com.yourname.shop.service;

import com.yourname.shop.entity.Customer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import com.yourname.shop.repository.CustomerRepository;

// Сервис для получения данных текущего авторизованного покупателя.
@Service
public class CustomerSecurityService {

    private final CustomerRepository customerRepository;

    public CustomerSecurityService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // Получаем email пользователя, который сейчас авторизован.
    public String getCurrentUserEmail() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return authentication.getName();
    }

    // Находим текущего покупателя в базе данных.
    public Customer getCurrentCustomer() {

        String email = getCurrentUserEmail();

        return customerRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Авторизованный покупатель не найден"
                        )
                );
    }

    // Проверяем, принадлежит ли профиль текущему покупателю.
    public boolean isCurrentCustomer(Long customerId) {

        Customer currentCustomer = getCurrentCustomer();

        return currentCustomer.getId().equals(customerId);
    }
}
