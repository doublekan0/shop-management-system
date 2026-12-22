
package com.yourname.shop.dto;

import com.yourname.shop.entity.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Данные заказа
public record OrderDTO(
        Long id,
        Long customerId,
        Long productId,
        Integer quantity,
        BigDecimal totalPrice,
        LocalDateTime orderDate,
        LocalDateTime deliveryDate,
        OrderStatus status
) {
}
