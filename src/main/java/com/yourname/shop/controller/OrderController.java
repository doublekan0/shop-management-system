
package com.yourname.shop.controller;

import com.yourname.shop.dto.OrderDTO;
import com.yourname.shop.entity.Order;
import com.yourname.shop.mapper.OrderMapper;
import com.yourname.shop.service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.yourname.shop.dto.OrderStatusRequest;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

// Контроллер для работы с заказами.
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Получить заказы текущего покупателя.
    @GetMapping
    public List<OrderDTO> getAllOrders() {

        return orderService.getAllOrders()
                .stream()
                .map(OrderMapper::toDTO)
                .toList();
    }

    // Получить заказ по ID.
    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(
            @PathVariable Long id) {

        return orderService.getOrderById(id)
                .map(OrderMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Создать заказ.
    @PostMapping
    public ResponseEntity<OrderDTO> createOrder(
            @RequestBody OrderDTO dto) {

        Order savedOrder = orderService.saveOrder(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(OrderMapper.toDTO(savedOrder));
    }

    // Обновить заказ.
    @PutMapping("/{id}")
    public ResponseEntity<OrderDTO> updateOrder(
            @PathVariable Long id,
            @RequestBody OrderDTO dto) {

        Order updatedOrder = orderService.updateOrder(id, dto);

        return ResponseEntity.ok(OrderMapper.toDTO(updatedOrder));
    }

    // Удалить заказ.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {

        if (orderService.getOrderById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        orderService.deleteOrder(id);

        return ResponseEntity.noContent().build();
    }

    // Изменение статуса заказа.
    // Доступ разрешён только администраторам.
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<OrderDTO> changeOrderStatus(
            @PathVariable Long id,
            @RequestBody OrderStatusRequest request) {

        Order updatedOrder = orderService.changeOrderStatus(
                id,
                request.status()
        );

        return ResponseEntity.ok(OrderMapper.toDTO(updatedOrder));
    }

}
