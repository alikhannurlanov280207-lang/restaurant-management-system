package com.example.register_form.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Указывает, что данный класс является сущностью для JPA
public class SubscriptionModel {

    @Id // Указывает, что поле является первичным ключом
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Стратегия автоматической генерации значений первичного ключа
    private Long id; // Уникальный идентификатор подписки

    private String email; // Email-адрес подписчика

    // Геттеры и сеттеры для доступа и изменения значений полей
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
}
