package com.example.practicecrud1.service.impl;

import com.example.practicecrud1.Entity.Student;
import com.example.practicecrud1.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class StudentServiceImpl implements StudentService {
    List<Student> students = new ArrayList<>();

    {
        Student s1=new Student(1,"swarna","swarna@123gmail.com");
        Student s2=new Student(2,"latha","latha@123gmail.com");
        Student s3=new Student(3,"mintu","mitu@gamil.com");
        Student s4=new Student(4,"chintu","chintu@gmail.com");
        Student s5=new Student(5,"tanvi","tanvi123@gmail.com");

        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
    }


    @Override
    public  Student createStudent(Student student) {
        students.add(student);
         return student;
    }

    @Override
    public List<Student> getStudents() {
        return students;
    }
}






