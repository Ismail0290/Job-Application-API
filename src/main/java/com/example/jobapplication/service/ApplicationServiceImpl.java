package com.example.jobapplication.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.jobapplication.dto.ApplicationRequestDto;
import com.example.jobapplication.entity.Application;
import com.example.jobapplication.entity.Job;
import com.example.jobapplication.entity.Student;
import com.example.jobapplication.exception.ResourceNotFoundException;
import com.example.jobapplication.repository.ApplicationRepository;
import com.example.jobapplication.repository.JobRepository;
import com.example.jobapplication.repository.StudentRepository;

@Service
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;

    public ApplicationServiceImpl(
            ApplicationRepository applicationRepository,
            StudentRepository studentRepository,
            JobRepository jobRepository) {

        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.jobRepository = jobRepository;
    }

    @Override
    public Application applyJob(ApplicationRequestDto dto) {

        // prevent duplicate application
        boolean alreadyApplied =
                applicationRepository.existsByStudentIdAndJobId(
                        dto.getStudentId(),
                        dto.getJobId());

        if (alreadyApplied) {
            throw new RuntimeException(
                    "Student already applied for this job");
        }

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        Job job = jobRepository.findById(dto.getJobId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Job not found"));

        Application application = new Application();

        application.setApplicationDate(LocalDate.now());
        application.setStatus("APPLIED");
        application.setStudent(student);
        application.setJob(job);

        return applicationRepository.save(application);
    }

    @Override
    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }
}