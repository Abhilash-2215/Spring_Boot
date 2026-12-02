package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    List<StudentEntity> findByDepartment(String department);

    @Query("select s from StudentEntity s where s.fee_status = :feeStatus")
    List<StudentEntity> findByFee_status(@Param("feeStatus") String feeStatus);
}