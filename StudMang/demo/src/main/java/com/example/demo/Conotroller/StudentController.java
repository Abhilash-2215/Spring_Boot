package com.example.demo.Conotroller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Services.StudentServices;

@RestController 
@RequestMapping("/api")
public class StudentController {

    public final StudentServices service;

    public StudentController(StudentServices service)
    {
        this.service=service;
    }
    @PostMapping("/students")
    public StudentEntity addStudent(@RequestBody StudentEntity student)
    {
        return service.addStudent(student);
    }
    @GetMapping("/studnets")
    public List<StudentEntity> display()
    {
        return service.getAllstudents();
    }
    @GetMapping("/students/{id}")
    public StudentEntity getbyid(@PathVariable int id)
    {
        return service.getStudentsById(id);
    }
    @PutMapping("/students/{id}")
    public void updatestu(@PathVariable int id, @RequestBody StudentEntity student)
    {
        service.updateStudents(id, student);
    }
    @DeleteMapping("/students/{id}")
    public String deletebyid(@PathVariable int id)
    {
        try{
            service.deleteByID(id);
            return "del sucess";
        }
        catch(Exception e){
            return "error";
        }
    }
    @GetMapping("/department/{department}")
    public List<StudentEntity> getbydepartment(@PathVariable String department)
        {
            return service.getStudByDep(department);
        }
    @GetMapping("fee-status/{status}")
    public List<StudentEntity> getfeedetails(@PathVariable String status)
        {
            return service.getStudentsByFee(status);
        }

}

