package com.example.demo.Controller;

import com.example.demo.Student;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    @GetMapping
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/{id}")
    public String getStudent(@PathVariable int id) {
        return "Displaying student with ID: " + id;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        return "Student added successfully: " + student.getName();
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {
        return "Student with ID " + id + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student with ID " + id + " deleted successfully";
    }
}