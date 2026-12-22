package com.yourname.shop.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

// Сущность покупателя интернет-магазина
@Entity
@Table(name = "customers")
public class Customer {

    // Уникальный идентификатор покупателя
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Электронная почта покупателя
    @Column(nullable = false, unique = true)
    private String email;

    // Пароль покупателя (в дальнейшем будем хранить его хэш)
    @Column(nullable = false)
    private String password;

    // Имя покупателя
    private String firstName;

    // Фамилия покупателя
    private String lastName;

    // Контактный телефон
    private String phone;

    // Дата регистрации покупателя
    private LocalDateTime createdAt;

    // Список заказов покупателя
    @OneToMany(mappedBy = "customer")
    private List<Order> orders = new ArrayList<>();

    // Роль пользователя в системе.
    @Enumerated(EnumType.STRING)
    @Column(name = "role")
    private UserRole role = UserRole.USER;

    // Конструктор без параметров
    public Customer() {
    }

    // Конструктор с параметрами
    public Customer(String email, String password,
                    String firstName, String lastName, String phone) {
        this.email = email;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.createdAt = LocalDateTime.now();
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}
