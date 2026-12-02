package com.example.demo.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {

    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity saveStudent(StudentEntity student) {
        return repository.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return repository.findAll();
    }

    public StudentEntity getStudentById(int id) {
        return repository.findById(id).orElseThrow();
    }

    public StudentEntity updateStudents(int id, StudentEntity student) {

        StudentEntity oldData = repository.findById(id).orElseThrow();

        oldData.setStudent_name(student.getStudent_name());
        oldData.setEmail(student.getEmail());
        oldData.setPhone_number(student.getPhone_number());
        oldData.setDepartment(student.getDepartment());
        oldData.setYear(student.getYear());
        oldData.setAdmission_date(student.getAdmission_date());
        oldData.setFee_status(student.getFee_status());

        return repository.save(oldData);
    }

    public void deleteByID(int id) {
        repository.deleteById(id);
    }

    public List<StudentEntity> getStudByDep(String department) {
        return repository.findByDepartment(department);
    }

    public List<StudentEntity> getStudentsByFee(String fee_status) {
        return repository.findByFee_status(fee_status);
    }
}