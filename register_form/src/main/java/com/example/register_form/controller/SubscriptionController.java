package com.example.register_form.controller;

import com.example.register_form.model.SubscriptionModel;
import com.example.register_form.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController // Указывает, что данный класс является REST-контроллером
@RequestMapping("/api/subscription") // Базовый URL для обработки запросов, связанных с подписками
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @Autowired // Внедрение зависимости через конструктор
    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping // Обрабатывает POST-запросы на /api/subscription
    public SubscriptionModel addSubscription(@RequestParam String email) {
        // Добавляет новую подписку на основе переданного email
        return subscriptionService.addSubscription(email);
    }
}
