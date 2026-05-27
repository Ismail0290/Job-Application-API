package com.example.jobapplication.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.jobapplication.dto.ApplicationRequestDto;
import com.example.jobapplication.entity.Application;
import com.example.jobapplication.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(
            ApplicationService applicationService) {

        this.applicationService = applicationService;
    }

    @PostMapping("/apply")
    public ResponseEntity<Application> applyJob(
            @RequestBody ApplicationRequestDto dto) {

        return ResponseEntity.ok(
                applicationService.applyJob(dto));
    }

    @GetMapping
    public ResponseEntity<List<Application>> getAllApplications() {

        return ResponseEntity.ok(
                applicationService.getAllApplications());
    }
}