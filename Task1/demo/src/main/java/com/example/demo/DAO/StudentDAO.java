package com.example.demo.DAO;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component 
public class StudentDAO {
    private final  StudentRepository repository;//retrieve from repository

    public StudentDAO(StudentRepository repository)
    {
        this.repository=repository;//to store in local repository 
    }
    
    public StudentEntity saveStudent(StudentEntity student)
    {
        return repository.save(student);//save is used to inserting the data(row)
    }
}
