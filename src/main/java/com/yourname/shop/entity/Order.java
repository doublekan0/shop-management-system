
package com.yourname.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// Сущность заказа интернет-магазина
@Entity
@Table(name = "orders")
public class Order {

    // Уникальный идентификатор заказа
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Покупатель, оформивший заказ
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // Товар, который входит в заказ
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Количество заказанных единиц товара
    @Column(nullable = false)
    private Integer quantity;

    // Итоговая стоимость заказа
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    // Дата и время оформления заказа
    private LocalDateTime orderDate;

    // Дата доставки заказа
    private LocalDateTime deliveryDate;

    // Текущий статус заказа
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    // Конструктор без параметров
    public Order() {
    }

    // Конструктор с параметрами
    public Order(Customer customer, Product product,
                 Integer quantity, BigDecimal totalPrice,
                 OrderStatus status) {
        this.customer = customer;
        this.product = product;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
        this.orderDate = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
