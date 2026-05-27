package com.example.jobapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jobapplication.entity.Application;

public interface ApplicationRepository
        extends JpaRepository<Application, Long> {

    boolean existsByStudentIdAndJobId(Long studentId, Long jobId);
}