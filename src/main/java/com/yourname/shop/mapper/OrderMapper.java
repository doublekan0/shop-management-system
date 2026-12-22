
package com.yourname.shop.mapper;

import com.yourname.shop.dto.OrderDTO;
import com.yourname.shop.entity.Order;

public class OrderMapper {

    public static OrderDTO toDTO(Order order) {
        return new OrderDTO(
                order.getId(),
                order.getCustomer() != null ? order.getCustomer().getId() : null,
                order.getProduct() != null ? order.getProduct().getId() : null,
                order.getQuantity(),
                order.getTotalPrice(),
                order.getOrderDate(),
                order.getDeliveryDate(),
                order.getStatus()
        );
    }

    public static Order toEntity(OrderDTO dto) {
        Order order = new Order();

        order.setId(dto.id());
        order.setQuantity(dto.quantity());
        order.setTotalPrice(dto.totalPrice());
        order.setOrderDate(dto.orderDate());
        order.setDeliveryDate(dto.deliveryDate());
        order.setStatus(dto.status());

        // Customer и Product устанавливаются отдельно
        // через репозитории в сервисном слое.

        return order;
    }
}
