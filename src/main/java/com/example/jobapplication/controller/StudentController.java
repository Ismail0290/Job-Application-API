package com.example.jobapplication.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.jobapplication.entity.Student;
import com.example.jobapplication.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // POST /students
    @PostMapping
    public Student createStudent(@Valid @RequestBody Student student) {

        return studentService.saveStudent(student);
    }

    // GET /students
    @GetMapping
    public List<Student> getAllStudents() {

        return studentService.getAllStudents();
    }

    // GET /students/{id}
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        return studentService.getStudentById(id);
    }

    // DELETE /students/{id}
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return "Student deleted successfully";
    }

    // BONUS
    // GET /students/branch/{branch}
    @GetMapping("/branch/{branch}")
    public List<Student> getStudentsByBranch(@PathVariable String branch) {

        return studentService.getStudentsByBranch(branch);
    }
}