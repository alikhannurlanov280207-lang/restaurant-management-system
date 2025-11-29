package com.example.register_form.repository;

import com.example.register_form.model.ReservationModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<ReservationModel, Integer> {
}
