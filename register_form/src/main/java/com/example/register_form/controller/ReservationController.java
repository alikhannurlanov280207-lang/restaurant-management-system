package com.example.register_form.controller;

import com.example.register_form.model.ReservationModel;
import com.example.register_form.service.ReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    // MVC: Показать страницу со списком бронирований
    @GetMapping("/reservations")
    public String showReservations(Model model) {
        model.addAttribute("reservations", reservationService.getAllReservations());
        return "reservations";
    }

    // MVC: Создать бронирование через форму и перенаправить пользователя
    @PostMapping("/reserve")
    public String createReservation(@ModelAttribute ReservationModel reservation) {
        reservationService.createReservation(reservation);
        return "redirect:/restaurant_page";
    }

    // MVC: Показать страницу ресторана
    @GetMapping("/restaurant_page")
    public String restaurantPage() {
        return "restaurant_page";
    }

    // REST API: Получить все бронирования в формате JSON
    @GetMapping("/api/reservations")
    @ResponseBody
    public List<ReservationModel> getAllReservations() {
        return reservationService.getAllReservations();
    }

    // REST API: Создать бронирование и вернуть данные в формате JSON
    @PostMapping("/api/reserve")
    @ResponseBody
    public ReservationModel createReservationApi(@RequestBody ReservationModel reservation) {
        return reservationService.createReservation(reservation);
    }
}
