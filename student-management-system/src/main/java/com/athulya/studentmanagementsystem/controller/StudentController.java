package com.athulya.studentmanagementsystem.controller;

import com.athulya.studentmanagementsystem.model.Student;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student){
        return student;
    }
}
