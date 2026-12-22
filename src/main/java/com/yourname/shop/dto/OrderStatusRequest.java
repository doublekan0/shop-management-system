package com.yourname.shop.dto;

import com.yourname.shop.entity.OrderStatus;

// Данные для изменения статуса заказа.
public record OrderStatusRequest(OrderStatus status) {
}
