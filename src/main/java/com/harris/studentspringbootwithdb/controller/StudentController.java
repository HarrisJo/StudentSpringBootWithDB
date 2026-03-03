package com.harris.studentspringbootwithdb.controller;

import com.harris.studentspringbootwithdb.entity.Student;
import com.harris.studentspringbootwithdb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/student")
    public String viewStudent(
            @RequestParam("rollno") int rollNo,
            @RequestParam("name") String name,
            @RequestParam("age") int age,
            @RequestParam("email") String email,
            Model model) {

        Student student = studentService.getStudent(rollNo, name, age, email);

        // Pass student to Thymeleaf template
        model.addAttribute("student", student);

        // If student is null → you can handle it in template or here
        // For now we just pass it (template will show fallback message)
        return "result";   // ← name of your HTML file (without .html)
    }
}