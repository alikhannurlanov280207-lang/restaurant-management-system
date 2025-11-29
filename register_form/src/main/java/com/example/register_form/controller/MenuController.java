package com.example.register_form.controller;

import com.example.register_form.model.MenuModel;
import com.example.register_form.service.MenuService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping("/menu")
    public String showMenu(Model model) {
        try {
            List<MenuModel> menus = menuService.getAllMenus();
            model.addAttribute("menuList", menus);
            return "menu";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Произошла ошибка при загрузке меню.");
            return "error_page";
        }
    }

    @PostMapping("/menu/checkout")
    public String checkout(@RequestParam List<Integer> selectedItems, Model model) {
        try {
            // Получаем список выбранных блюд
            List<MenuModel> selectedMenus = menuService.getMenusByIds(selectedItems);

            // Логика подсчета общей стоимости
            double total = selectedMenus.stream().mapToDouble(MenuModel::getPrice).sum();
            model.addAttribute("selectedMenus", selectedMenus);
            model.addAttribute("totalPrice", total);

            return "reservation_confirmation"; // Страница подтверждения
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Произошла ошибка при оплате.");
            return "error_page";
        }
    }
}
