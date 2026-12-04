package ru.empolova.courseproj.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Сущность «Студент», отображается на таблицу STUDENTS.
 */
@Entity
@Table(name = "STUDENTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /** Имя */
    @Column(name = "name", length = 15)
    private String name;

    /** Фамилия */
    @Column(name = "surname", length = 25)
    private String surname;

    /** Факультет */
    @Column(name = "faculty", length = 20)
    private String faculty;

    /** Возраст */
    private Integer age;
}