package com.example.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping("/student")

public class StudentController {
    @GetMapping("/student/{student}")
    public String hi1(@PathVariable String student)
    {
        return student;
    }
    @GetMapping("/name/{name}")
    public String hi(@PathVariable String name)
    {
        return name;
    }
    @GetMapping ("/department/{department}")
    public String ni(@PathVariable String department)
    {
        return department;
}}
