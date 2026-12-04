package ru.empolova.courseproj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.empolova.courseproj.entity.Student;

/**
 * DAO для работы с таблицей STUDENTS.
 */
public interface StudentRepository extends JpaRepository<Student, Integer> {
}