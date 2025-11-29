package com.example.register_form.service;

import com.example.register_form.model.ReservationModel;
import com.example.register_form.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Аннотация, указывающая, что этот класс является сервисом (бизнес-логика)
public class ReservationService {

    private final ReservationRepository reservationRepository; // Репозиторий для работы с данными о бронированиях

    // Конструктор для внедрения зависимости ReservationRepository
    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    // Метод для получения списка всех бронирований
    public List<ReservationModel> getAllReservations() {
        return reservationRepository.findAll();
    }

    // Метод для создания нового бронирования
    public ReservationModel createReservation(ReservationModel reservation) {
        return reservationRepository.save(reservation);
    }
}
