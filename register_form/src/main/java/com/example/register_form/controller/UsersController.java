package com.example.register_form.controller;

import com.example.register_form.model.UsersModel;
import com.example.register_form.service.UsersService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

@Controller // Указывает, что этот класс является контроллером Spring MVC
public class UsersController {

    private final UsersService usersService;

    // Конструктор для внедрения зависимости UsersService
    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @GetMapping("/register") // Обрабатывает GET-запросы для страницы регистрации
    public ModelAndView getRegisterPage() {
        ModelAndView modelAndView = new ModelAndView("register_page"); // Возвращает представление для страницы регистрации
        modelAndView.addObject("registerRequest", new UsersModel()); // Добавляет пустую модель UsersModel в представление
        return modelAndView;
    }

    @GetMapping("/login") // Обрабатывает GET-запросы для страницы входа
    public ModelAndView getLoginPage() {
        ModelAndView modelAndView = new ModelAndView("login_page"); // Возвращает представление для страницы входа
        modelAndView.addObject("loginRequest", new UsersModel()); // Добавляет пустую модель UsersModel в представление
        return modelAndView;
    }

    @PostMapping("/register") // Обрабатывает POST-запросы для регистрации
    public String register(@ModelAttribute UsersModel usersModel) {
        // Регистрирует нового пользователя, используя данные из модели
        UsersModel registeredUser = usersService.registerUser(
                usersModel.getLogin(),
                usersModel.getPassword(),
                usersModel.getEmail()
        );
        if (registeredUser == null) { // Если регистрация не удалась, возвращает страницу ошибки
            return "error_page";
        }
        return "redirect:/login"; // Перенаправляет на страницу входа после успешной регистрации
    }

    @PostMapping("/login") // Обрабатывает POST-запросы для входа
    public String login(@ModelAttribute UsersModel usersModel, Model model, HttpSession session) {
        // Аутентифицирует пользователя, используя данные из модели
        UsersModel authenticated = usersService.authenticate(
                usersModel.getLogin(),
                usersModel.getPassword()
        );

        if (authenticated != null) {
            session.setAttribute("currentUser", authenticated); // Сохраняет информацию о пользователе в сессии
            return "redirect:/restaurant"; // Перенаправляет на страницу ресторана
        } else {
            model.addAttribute("error", "Invalid login or password"); // Добавляет сообщение об ошибке в модель
            return "error_page"; // Возвращает страницу ошибки
        }
    }

    @GetMapping("/restaurant") // Обрабатывает GET-запросы для страницы ресторана
    public String getRestaurantPage(HttpSession session, Model model) {
        // Извлекает текущего пользователя из сессии
        UsersModel currentUser = (UsersModel) session.getAttribute("currentUser");

        if (currentUser == null) { // Если пользователь не аутентифицирован, перенаправляет на страницу входа
            return "redirect:/login";
        }

        model.addAttribute("user", currentUser); // Передает информацию о пользователе в модель
        return "restaurant_page"; // Возвращает представление для страницы ресторана
    }
}
