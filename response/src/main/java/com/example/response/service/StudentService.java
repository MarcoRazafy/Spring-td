package com.example.response.service;

import com.example.response.entity.Student;
import com.example.response.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> addStudents(List<Student> students) {
        studentRepository.saveAll(students);
        return studentRepository.findAll();
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public String getStudentsAsText() {
        return studentRepository.findAll()
                .stream()
                .map(student -> student.getFirstName() + " " + student.getLastName())
                .collect(Collectors.joining(", "));
    }
}