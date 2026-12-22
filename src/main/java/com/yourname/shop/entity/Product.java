
package com.yourname.shop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Указываем, что класс является сущностью базы данных
@Entity

// Задаём название таблицы
@Table(name = "products")
public class Product {

    // Уникальный идентификатор товара
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Название товара
    @Column(nullable = false)
    private String name;

    // Артикул товара
    @Column(unique = true, nullable = false)
    private String sku;

    // Цена товара
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // Количество товара на складе
    private Integer stockQuantity;

    // Описание товара
    private String description;

    // Дата создания записи
    private LocalDateTime createdAt;

    // Связь с брендом: много товаров могут принадлежать одному бренду
    @ManyToOne
    @JoinColumn(name = "brand_id")
    private Brand brand;

    // Связь с категорией
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Список заказов, в которых присутствует товар
    @OneToMany(mappedBy = "product")
    private List<Order> orders = new ArrayList<>();

    // Конструктор без параметров
    public Product() {
    }

    // Конструктор с основными параметрами
    public Product(String name, String sku, BigDecimal price,
                   Integer stockQuantity, String description) {
        this.name = name;
        this.sku = sku;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    // Получение и изменение идентификатора
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // Получение и изменение названия
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }
}
