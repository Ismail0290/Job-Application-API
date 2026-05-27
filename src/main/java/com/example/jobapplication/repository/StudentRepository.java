package com.example.jobapplication.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jobapplication.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByBranch(String branch);

}