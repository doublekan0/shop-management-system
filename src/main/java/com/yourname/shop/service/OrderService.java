
package com.yourname.shop.service;

import com.yourname.shop.dto.OrderDTO;
import com.yourname.shop.entity.Order;

import java.util.List;
import java.util.Optional;

import com.yourname.shop.entity.OrderStatus;

// Интерфейс бизнес-логики заказов.
public interface OrderService {

    List<Order> getAllOrders();

    Optional<Order> getOrderById(Long id);

    // Создание заказа.
    Order saveOrder(OrderDTO dto);

    // Изменение статуса заказа.
    Order changeOrderStatus(Long id, OrderStatus newStatus);

    // Обновление заказа.
    Order updateOrder(Long id, OrderDTO dto);

    void deleteOrder(Long id);


}
