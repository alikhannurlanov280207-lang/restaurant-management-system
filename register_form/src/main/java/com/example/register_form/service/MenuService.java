package com.example.register_form.service;

import com.example.register_form.model.MenuModel;
import com.example.register_form.repository.MenuRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Аннотация, указывающая, что этот класс является сервисом (бизнес-логика)
public class MenuService {

    private final MenuRepository menuRepository; // Репозиторий для работы с данными меню

    // Конструктор для внедрения зависимости MenuRepository
    public MenuService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    // Метод для получения списка всех меню
    public List<MenuModel> getAllMenus() {
        return menuRepository.findAll();
    }

    // Метод для создания нового меню
    public MenuModel createMenu(MenuModel menu) {
        return menuRepository.save(menu);
    }

    // Метод для получения списка меню по их идентификаторам
    public List<MenuModel> getMenusByIds(List<Integer> ids) {
        return menuRepository.findAllById(ids);
    }
}
