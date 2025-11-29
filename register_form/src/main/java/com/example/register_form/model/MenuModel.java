package com.example.register_form.model;

import jakarta.persistence.*;

@Entity // Аннотация указывает, что этот класс является сущностью для JPA
@Table(name = "menu") // Определяет таблицу базы данных, соответствующую этой сущности
public class MenuModel {

    @Id // Указывает, что поле является первичным ключом
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Определяет стратегию генерации значения первичного ключа
    private Integer id;

    private String name; // Название блюда
    private String description; // Описание блюда
    private Double price; // Цена блюда

    @ManyToOne // Определяет связь "многие к одному" с другой сущностью
    @JoinColumn(name = "user_id", nullable = false) // Связывает это поле с внешним ключом в таблице
    private UsersModel user; // Пользователь, связанный с этим меню

    // Getters и Setters для доступа к полям и их изменения
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public UsersModel getUser() {
        return user;
    }

    public void setUser(UsersModel user) {
        this.user = user;
    }
}
