package com.example.query.controller;

import com.example.query.entity.Student;
import com.example.query.service.StudentService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name) {
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> students) {
        List<Student> allStudents = studentService.addStudents(students);

        StringBuilder result = new StringBuilder();
        for (Student student : allStudents) {
            result.append(student.getFirstName())
                    .append(" ")
                    .append(student.getLastName())
                    .append(", ");
        }

        if (!allStudents.isEmpty()) {
            result.setLength(result.length() - 2);
        }

        return result.toString();
    }

    @GetMapping(value = "/students", produces = MediaType.TEXT_PLAIN_VALUE)
    public String getStudents(@RequestHeader(value = "Accept", defaultValue = "text/plain") String accept) {
        if (!accept.equals("text/plain")) {
            return "Format non supporté.";
        }

        return studentService.getStudentsAsText();
    }
}