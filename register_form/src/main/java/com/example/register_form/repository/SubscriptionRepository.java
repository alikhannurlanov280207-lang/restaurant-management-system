package com.example.register_form.repository;

import com.example.register_form.model.SubscriptionModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubscriptionRepository extends JpaRepository<SubscriptionModel, Long> {
}

