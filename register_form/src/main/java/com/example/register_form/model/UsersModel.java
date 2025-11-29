package com.example.register_form.model;

import jakarta.persistence.*;

@Entity // Указывает, что данный класс является сущностью JPA
@Table(name = "users") // Определяет таблицу базы данных, с которой связана эта сущность
public class UsersModel {

    @Id // Указывает, что поле является первичным ключом
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Стратегия автоматической генерации значения первичного ключа
    private Integer id; // Уникальный идентификатор пользователя

    @Column(nullable = false, unique = true) // Поле не может быть null и должно быть уникальным
    private String login; // Логин пользователя

    @Column(nullable = false, unique = true) // Поле не может быть null и должно быть уникальным
    private String email; // Email пользователя

    @Column(nullable = false) // Поле не может быть null
    private String password; // Пароль пользователя

    // Геттеры и сеттеры для доступа и изменения значений полей
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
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
}
