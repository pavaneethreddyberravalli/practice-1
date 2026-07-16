package com.example.practicecrud1.Entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class Student {
    private Integer id;
    private String name;
    private String email;

}
