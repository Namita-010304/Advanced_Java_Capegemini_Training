package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }
    // 1️⃣ GET /register
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    // 2️⃣ POST /register
    @PostMapping("/register")
    public String registerStudent(@ModelAttribute("student") Student student,
                                  Model model) {

        studentService.saveStudent(student);

        model.addAttribute("message", "Student Registered Successfully!");
        model.addAttribute("totalStudents", studentService.getTotalStudents());

        return "success";
    }

    // 3️⃣ GET /student  s
    @GetMapping("/students")
    public String viewAllStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }
    // 4️⃣ GET /delete/{id}
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/students";
    }
}
