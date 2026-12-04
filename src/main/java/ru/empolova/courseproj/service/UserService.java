package ru.empolova.courseproj.service;

import ru.empolova.courseproj.dto.UserRegistrationDto;
import ru.empolova.courseproj.entity.User;

/**
 * Сервис работы с пользователями: регистрация и поиск.
 */
public interface UserService {

    /** Зарегистрировать пользователя из данных формы */
    User save(UserRegistrationDto dto);

    /** Найти пользователя по email */
    User findByEmail(String email);
}