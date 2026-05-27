package com.example.jobapplication.service;

import java.util.List;

import com.example.jobapplication.entity.Job;

public interface JobService {

    Job saveJob(Job job);

    List<Job> getAllJobs();
}