package com.example.query.repository;

import com.example.query.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public List<Student> findAll() {
        return students;
    }

    public void saveAll(List<Student> newStudents) {
        students.addAll(newStudents);
    }
}