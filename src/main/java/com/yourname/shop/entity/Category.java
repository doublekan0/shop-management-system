
package com.yourname.shop.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

// Сущность категории товаров
@Entity
@Table(name = "categories")
public class Category {

    // Уникальный идентификатор категории
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Название категории
    @Column(nullable = false, unique = true)
    private String name;

    // Описание категории
    private String description;

    // Список товаров, относящихся к категории
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();

    // Конструктор без параметров
    public Category() {
    }

    // Конструктор с параметрами
    public Category(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
