
package com.yourname.shop.service.impl;

import com.yourname.shop.dto.OrderDTO;
import com.yourname.shop.entity.Order;
import com.yourname.shop.entity.OrderStatus;
import com.yourname.shop.entity.Customer;
import com.yourname.shop.entity.Product;
import com.yourname.shop.repository.OrderRepository;
import com.yourname.shop.repository.ProductRepository;
import com.yourname.shop.service.OrderService;
import com.yourname.shop.service.CustomerSecurityService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// Реализация бизнес-логики заказов.
@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CustomerSecurityService customerSecurityService;

    // Получаем необходимые зависимости.
    public OrderServiceImpl(
            OrderRepository orderRepository,
            ProductRepository productRepository,
            CustomerSecurityService customerSecurityService) {

        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.customerSecurityService = customerSecurityService;
    }

    // Получаем заказы текущего покупателя.
    @Override
    public List<Order> getAllOrders() {

        Customer customer = customerSecurityService.getCurrentCustomer();

        return orderRepository.findAllByCustomer_Id(customer.getId());
    }

    // Получаем собственный заказ.
    @Override
    public Optional<Order> getOrderById(Long id) {

        Customer customer = customerSecurityService.getCurrentCustomer();

        return orderRepository.findById(id)
                .filter(order ->
                        order.getCustomer().getId().equals(customer.getId())
                );
    }

    // Создаём заказ и уменьшаем остаток товара.
    @Override
    @Transactional
    public Order saveOrder(OrderDTO dto) {

        Customer customer = customerSecurityService.getCurrentCustomer();

        if (dto.productId() == null) {
            throw new IllegalArgumentException("Не указан товар");
        }

        if (dto.quantity() == null || dto.quantity() <= 0) {
            throw new IllegalArgumentException(
                    "Количество товара должно быть больше нуля"
            );
        }

        Product product = productRepository.findById(dto.productId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Товар не найден")
                );

        int stock = product.getStockQuantity() == null
                ? 0
                : product.getStockQuantity();

        if (stock < dto.quantity()) {
            throw new IllegalArgumentException(
                    "Недостаточно товара на складе"
            );
        }

        if (product.getPrice() == null) {
            throw new IllegalArgumentException(
                    "У товара не указана цена"
            );
        }

        // Списываем товар со склада.
        product.setStockQuantity(stock - dto.quantity());
        productRepository.save(product);

        // Создаём заказ.
        Order order = new Order();

        order.setCustomer(customer);
        order.setProduct(product);
        order.setQuantity(dto.quantity());

        // Рассчитываем стоимость заказа.
        BigDecimal totalPrice = product.getPrice()
                .multiply(BigDecimal.valueOf(dto.quantity()));

        order.setTotalPrice(totalPrice);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        return orderRepository.save(order);
    }

    // Обновляем заказ и корректируем остатки.
    @Override
    @Transactional
    public Order updateOrder(Long id, OrderDTO dto) {

        Order order = getOrderById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Заказ не найден или доступ запрещён"
                        )
                );

        // Изменять можно только ожидающие заказы.
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Можно изменять только ожидающие заказы"
            );
        }

        if (dto.productId() == null) {
            throw new IllegalArgumentException("Не указан товар");
        }

        if (dto.quantity() == null || dto.quantity() <= 0) {
            throw new IllegalArgumentException(
                    "Количество должно быть больше нуля"
            );
        }

        // Запоминаем старый товар и количество.
        Product oldProduct = order.getProduct();
        int oldQuantity = order.getQuantity();

        // Находим новый товар.
        Product newProduct = productRepository.findById(dto.productId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Товар не найден")
                );

        if (newProduct.getPrice() == null) {
            throw new IllegalArgumentException(
                    "У товара не указана цена"
            );
        }

        int newStock = newProduct.getStockQuantity() == null
                ? 0
                : newProduct.getStockQuantity();

        // Если товар не изменился.
        if (oldProduct.getId().equals(newProduct.getId())) {

            // Учитываем ранее зарезервированный товар.
            int availableStock = newStock + oldQuantity;

            if (availableStock < dto.quantity()) {
                throw new IllegalArgumentException(
                        "Недостаточно товара на складе"
                );
            }

            newProduct.setStockQuantity(
                    availableStock - dto.quantity()
            );

            productRepository.save(newProduct);

        } else {

            // Проверяем наличие нового товара.
            if (newStock < dto.quantity()) {
                throw new IllegalArgumentException(
                        "Недостаточно нового товара на складе"
                );
            }

            // Списываем новый товар.
            newProduct.setStockQuantity(newStock - dto.quantity());
            productRepository.save(newProduct);

            // Возвращаем старый товар на склад.
            int oldStock = oldProduct.getStockQuantity() == null
                    ? 0
                    : oldProduct.getStockQuantity();

            oldProduct.setStockQuantity(oldStock + oldQuantity);
            productRepository.save(oldProduct);
        }

        // Обновляем данные заказа.
        order.setProduct(newProduct);
        order.setQuantity(dto.quantity());

        // Пересчитываем стоимость.
        order.setTotalPrice(
                newProduct.getPrice()
                        .multiply(BigDecimal.valueOf(dto.quantity()))
        );

        return orderRepository.save(order);
    }

    // Удаляем ожидающий заказ и возвращаем товар на склад.
    @Override
    @Transactional
    public void deleteOrder(Long id) {

        Order order = getOrderById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Заказ не найден или доступ запрещён"
                        )
                );

        // Удалять можно только ожидающие заказы.
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Удалять можно только ожидающие заказы"
            );
        }

        Product product = order.getProduct();

        int stock = product.getStockQuantity() == null
                ? 0
                : product.getStockQuantity();

        // Возвращаем товар на склад.
        product.setStockQuantity(stock + order.getQuantity());
        productRepository.save(product);

        // Удаляем заказ.
        orderRepository.delete(order);
    }

    // Изменяем статус заказа.
    @Override
    @Transactional
    public Order changeOrderStatus(Long id, OrderStatus newStatus) {

        // Проверяем новый статус.
        if (newStatus == null) {
            throw new IllegalArgumentException(
                    "Не указан новый статус заказа"
            );
        }

        // Находим заказ.
        Order order = orderRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Заказ не найден")
                );

        OrderStatus currentStatus = order.getStatus();

        if (currentStatus == null) {
            throw new IllegalArgumentException(
                    "У заказа не указан текущий статус"
            );
        }

        // Проверяем допустимость перехода между статусами.
        boolean allowed = switch (currentStatus) {

            case PENDING ->
                    newStatus == OrderStatus.PAID
                            || newStatus == OrderStatus.CANCELLED;

            case PAID ->
                    newStatus == OrderStatus.SHIPPED
                            || newStatus == OrderStatus.CANCELLED;

            case SHIPPED ->
                    newStatus == OrderStatus.DELIVERED;

            case DELIVERED, CANCELLED -> false;
        };

        if (!allowed) {
            throw new IllegalArgumentException(
                    "Недопустимый переход статуса: "
                            + currentStatus + " -> " + newStatus
            );
        }

        // При отмене возвращаем товар на склад.
        if (newStatus == OrderStatus.CANCELLED) {

            Product product = order.getProduct();

            int stock = product.getStockQuantity() == null
                    ? 0
                    : product.getStockQuantity();

            product.setStockQuantity(stock + order.getQuantity());
            productRepository.save(product);
        }

        // Устанавливаем дату доставки.
        if (newStatus == OrderStatus.DELIVERED) {
            order.setDeliveryDate(LocalDateTime.now());
        }

        order.setStatus(newStatus);

        return orderRepository.save(order);
    }
}
