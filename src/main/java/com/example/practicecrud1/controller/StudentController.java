package com.example.practicecrud1.controller;

import com.example.practicecrud1.Entity.Student;
import com.example.practicecrud1.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/pract")
    public Student createStudent(Student student) {
        studentService.createStudent(student);
        return student;
    }
@GetMapping
    public List<Student> getStudents() {
        return studentService.getStudents();
    }
}
