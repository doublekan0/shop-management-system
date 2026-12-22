
package com.yourname.shop.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

// Сущность, представляющая бренд товара
@Entity
@Table(name = "brands")
public class Brand {

    // Уникальный идентификатор бренда
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Название бренда
    @Column(nullable = false, unique = true)
    private String name;

    // Страна производителя
    private String country;

    // Описание бренда
    private String description;

    // Список товаров данного бренда
    @OneToMany(mappedBy = "brand", cascade = CascadeType.ALL)
    private List<Product> products = new ArrayList<>();

    // Конструктор без параметров
    public Brand() {
    }

    // Конструктор с параметрами
    public Brand(String name, String country, String description) {
        this.name = name;
        this.country = country;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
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
