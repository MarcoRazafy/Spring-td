package com.example.query.service;

import com.example.query.entity.Student;
import com.example.query.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
        List<Student> students = studentRepository.findAll();
        List<String> names = new ArrayList<>();

        for (Student student : students) {
            names.add(student.getFirstName() + " " + student.getLastName());
        }

        return String.join(", ", names);
    }
}