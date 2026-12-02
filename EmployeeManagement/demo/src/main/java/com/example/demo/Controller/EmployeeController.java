package com.example.demo.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Services.EmployeeServices;

@RestController 
@RequestMapping("/api")
public class EmployeeController {

    private EmployeeServices service;
    public EmployeeController(EmployeeServices service)
    {
        this.service=service;
    }
    @PostMapping("/employees")
    public EmployeeEntity addstudent(@RequestBody EmployeeEntity Employee)
    {
        return service.addEmployee(Employee);
    }
    @GetMapping("/employees")
    
    public List<EmployeeEntity> getallStudents()
        {
            return service.allEmployees();
        }
    
    @GetMapping("/employees/{id}")
    public EmployeeEntity getByid(@PathVariable int id)
    {
        return service.getbyID(id);
    }
    @PutMapping ("/employees/{id}")
    public EmployeeEntity update(@PathVariable int id,@RequestParam EmployeeEntity employee)
    {
        return service.updatdeEmployee(id, employee);
    }
    @DeleteMapping ("/employees/{id}")
    public String delete(@PathVariable int id)
    {
        try{
            service.deletebyid(id);
            return "deleted";

        }
        catch(Exception e)
        {
            return "Errorr";
        }
    }
    @GetMapping("/department/{department}")
    public List<EmployeeEntity> getbydep(@PathVariable String department)
    {
        return service.getbyDept(department);
    } 
    @GetMapping ("/designation/{designation}")
    public List<EmployeeEntity> getbydes(@PathVariable String designation)
    {
        return service.getbyDesi(designation);
    }


    
}
