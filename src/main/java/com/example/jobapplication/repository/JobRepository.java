package com.example.jobapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jobapplication.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}