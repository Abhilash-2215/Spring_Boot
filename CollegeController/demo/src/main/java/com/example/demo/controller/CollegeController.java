package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping("/{college}")
    public String college(@PathVariable String college) {
        return college;
    }

    @GetMapping("/department/{department}")
    public String department(@PathVariable String department) {
        return department;
    }

    @GetMapping("/course/{course}")
    public String course(@PathVariable String course) {
        return course;
    }
}
