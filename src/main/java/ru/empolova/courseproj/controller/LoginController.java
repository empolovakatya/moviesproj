package ru.empolova.courseproj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.empolova.courseproj.repository.UserRepository;

/**
 * Страницы входа и список зарегистрированных пользователей.
 */
@Controller
public class LoginController {

    private final UserRepository userRepository;

    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /** Форма входа; Security сам обработает POST /login */
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    /** Список всех зарегистрированных пользователей */
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }
}