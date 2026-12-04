package ru.empolova.courseproj.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.empolova.courseproj.entity.Student;
import ru.empolova.courseproj.repository.StudentRepository;

/**
 * Веб-контроллер работы со студентами.
 */
@Controller
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /** Список всех студентов */
    @GetMapping("/list")
    public String listStudents(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "list-students";
    }

    /** Пустая форма добавления студента */
    @GetMapping("/addStudentForm")
    public String addStudentForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student);
        return "add-student-form";
    }

    /** Сохранение студента из формы (нового или изменённого) */
    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentRepository.save(student);
        return "redirect:/list";
    }

    /** Форма изменения студента с заполненными полями */
    @GetMapping("/showUpdateForm")
    public String showUpdateForm(@RequestParam("studentId") int id, Model model) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("student " + id + " not found"));
        model.addAttribute("student", student);
        return "add-student-form";
    }

    /** Удаление студента */
    @GetMapping("/deleteStudent")
    public String deleteStudent(@RequestParam("studentId") int id) {
        studentRepository.deleteById(id);
        return "redirect:/list";
    }
}