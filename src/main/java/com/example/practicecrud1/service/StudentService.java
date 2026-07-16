package com.example.practicecrud1.service;

import com.example.practicecrud1.Entity.Student;

import java.util.List;

public interface StudentService {


    public  Student createStudent(Student student);
    public List<Student> getStudents();
}
