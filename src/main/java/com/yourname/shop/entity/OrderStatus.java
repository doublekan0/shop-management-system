package com.yourname.shop.entity;

// Возможные статусы заказа
public enum OrderStatus {
    PENDING,    // Ожидает обработки
    PAID,       // Оплачен
    SHIPPED,    // Отправлен
    DELIVERED,  // Доставлен
    CANCELLED   // Отменён
}