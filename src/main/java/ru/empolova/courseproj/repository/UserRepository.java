package ru.empolova.courseproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.empolova.courseproj.entity.User;

/**
 * DAO для работы с таблицей USERS.
 */
public interface UserRepository extends JpaRepository<User, Integer> {

    /** Найти пользователя по email (он же логин) */
    User findByEmail(String email);
}