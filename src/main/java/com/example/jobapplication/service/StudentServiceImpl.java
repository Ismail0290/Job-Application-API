package com.example.jobapplication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.jobapplication.entity.Student;
import com.example.jobapplication.exception.ResourceNotFoundException;
import com.example.jobapplication.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Override
    public void deleteStudent(Long id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }

    @Override
    public List<Student> getStudentsByBranch(String branch) {
        return studentRepository.findByBranch(branch);
    }
}