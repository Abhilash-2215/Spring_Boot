package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Service.StudentService;

@RestController 
public class StudentCntroller {

    public final StudentService service;

    public StudentCntroller(StudentService service)
    {
        this.service=service;
    }
    @GetMapping 
    public String name()
    {
        return "hello";
    } 
    @PostMapping 
    public StudentEntity addStudent(@RequestBody StudentEntity name)
    {
        return service.addStudent(name);
    }
}
