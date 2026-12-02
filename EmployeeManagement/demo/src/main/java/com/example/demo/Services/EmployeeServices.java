package com.example.demo.Services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.DAO.EmployeeDAO;
import com.example.demo.Model.EmployeeEntity;

@Service 
public class EmployeeServices {
    public EmployeeDAO dao;

    public EmployeeServices(EmployeeDAO dao) {
        this.dao=dao;
    }
    public EmployeeEntity addEmployee(EmployeeEntity Employee)
    {
        return dao.saveStudent(Employee);
    }
    public List<EmployeeEntity> allEmployees()
    {
        return dao.getAllEmployees();
    }
    public EmployeeEntity getbyID(int id)
    {
        return dao.getbyid(id);
    }
    public EmployeeEntity updatdeEmployee(int id,EmployeeEntity employee)
    {
        return dao.updateEmployee(id, employee);
    }
    public void deletebyid(int id)
    {
        dao.deletebyid(id);
    }
    public List<EmployeeEntity> getbyDept(String department)
    {
        return dao.getbyDepartment(department);
    }
    public List<EmployeeEntity> getbyDesi(String designation)
    {
        return dao.getbyDesignation(designation);
    }

    

    
}
