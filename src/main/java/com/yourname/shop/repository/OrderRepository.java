
package com.yourname.shop.repository;

import com.yourname.shop.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// Репозиторий для работы с заказами.
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Получаем только заказы конкретного покупателя.
    List<Order> findAllByCustomer_Id(Long customerId);
}
