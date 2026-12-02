package com.example.demo.DAO;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.EmployeeEntity;
import com.example.demo.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    public EmployeeRepository repository;
    public EmployeeDAO(EmployeeRepository  repository)
    {
        this.repository=repository;
    
    }
public EmployeeEntity  saveStudent(EmployeeEntity employee)
{
    return repository.save(employee);
}
public List<EmployeeEntity> getAllEmployees()
{
    return repository.findAll();
}
public EmployeeEntity getbyid(int id)
{
    return repository.findById(id).orElseThrow();
}
public EmployeeEntity updateEmployee(int id,EmployeeEntity employee)
{
    EmployeeEntity oldData=repository.findById(id).orElseThrow();
    oldData.setEmployee_name(employee.getEmployee_name());
    oldData.setEmail(employee.getEmail());
    oldData.setPhone_number(employee.getPhone_number());
    oldData.setDesignation(employee.getDesignation());
    oldData.setDepartment(employee.getDepartment());
    oldData.setSalary(employee.getSalary());
    oldData.setJoining_date(employee.getJoining_date());
    return repository.save(employee);
}
public void deletebyid(int id)
{
    repository.deleteById(id);
}
public List<EmployeeEntity> getbyDepartment(String department)
{
    return repository.findByDepartment(department);
}
public List<EmployeeEntity> getbyDesignation(String designation)
{
    return repository.findByDesignation(designation);
}
}
