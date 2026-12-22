
package com.yourname.shop.dto;

// Данные покупателя
public record CustomerDTO(
        Long id,
        String email,
        String firstName,
        String lastName,
        String phone
) {
}
