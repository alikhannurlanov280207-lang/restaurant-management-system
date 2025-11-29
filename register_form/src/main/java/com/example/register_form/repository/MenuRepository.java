package com.example.register_form.repository;

import com.example.register_form.model.MenuModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<MenuModel, Integer> {
}
