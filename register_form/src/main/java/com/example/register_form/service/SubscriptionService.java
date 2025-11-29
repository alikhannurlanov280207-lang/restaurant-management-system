package com.example.register_form.service;

import com.example.register_form.model.SubscriptionModel;
import com.example.register_form.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService {

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    public SubscriptionModel addSubscription(String email) {
        SubscriptionModel subscription = new SubscriptionModel();
        subscription.setEmail(email);
        return subscriptionRepository.save(subscription);
    }
}

