package ru.empolova.courseproj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.empolova.courseproj.dto.UserRegistrationDto;
import ru.empolova.courseproj.entity.User;
import ru.empolova.courseproj.repository.RoleRepository;
import ru.empolova.courseproj.repository.UserRepository;
import ru.empolova.courseproj.service.UserService;

import jakarta.validation.Valid;

/**
 * Контроллер регистрации и входа пользователей.
 */
@Controller
@RequestMapping("/register")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserController(UserService userService,
                          UserRepository userRepository,
                          RoleRepository roleRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    /** Пустая форма регистрации */
    @GetMapping
    public String registerForm(Model model) {
        model.addAttribute("user", new UserRegistrationDto());
        return "register";
    }

    /** Обработка формы регистрации */
    @PostMapping("/save")
    public String registerSave(@ModelAttribute("user") @Valid UserRegistrationDto dto,
                               BindingResult result, Model model) {
        // валидация из аннотаций DTO (@Email, @Size, ...)
        if (result.hasErrors()) {
            return "register";   // вернуться на форму с сообщениями об ошибках
        }
        // повторно регистрировать один email нельзя
        if (userRepository.findByEmail(dto.getEmail()) != null) {
            model.addAttribute("emailError", "Пользователь с таким email уже есть");
            return "register";
        }
        userService.save(dto);
        return "redirect:/register?success";   // форма покажет "successfully registered"
    }
}