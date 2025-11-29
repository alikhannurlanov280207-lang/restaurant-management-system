package com.example.register_form.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Указывает, что этот класс является сущностью для JPA
public class ReservationModel {

    @Id // Указывает, что поле является первичным ключом
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Стратегия генерации значения первичного ключа
    private Integer id; // Уникальный идентификатор бронирования

    private String name; // Имя человека, сделавшего бронирование
    private String phone; // Номер телефона для связи
    private int numberOfPeople; // Количество человек
    private String reservationDate; // Дата бронирования
    private String reservationTime; // Время бронирования
    private String message; // Дополнительное сообщение или комментарий

    // Геттеры и сеттеры для доступа и изменения значений полей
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    public String getReservationDate() {
        return reservationDate;
    }

    public void setReservationDate(String reservationDate) {
        this.reservationDate = reservationDate;
    }

    public String getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(String reservationTime) {
        this.reservationTime = reservationTime;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
