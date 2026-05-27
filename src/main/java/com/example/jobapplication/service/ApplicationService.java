package com.example.jobapplication.service;

import java.util.List;

import com.example.jobapplication.dto.ApplicationRequestDto;
import com.example.jobapplication.entity.Application;

public interface ApplicationService {

    Application applyJob(ApplicationRequestDto dto);

    List<Application> getAllApplications();
}