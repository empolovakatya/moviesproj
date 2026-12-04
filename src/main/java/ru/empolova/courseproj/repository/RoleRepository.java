package ru.empolova.courseproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.empolova.courseproj.entity.Role;

import java.util.Optional;

/**
 * DAO для работы с таблицей ROLES.
 */
public interface RoleRepository extends JpaRepository<Role, Integer> {

    /** Найти роль по имени (ADMIN или USER) */
    Optional<Role> findByName(String name);
}