package com.example.controller;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.example.model.Student;
import com.example.exception.StudentNotFoundException;
import com.example.exception.InvalidInputException;

@RestController
@RequestMapping("/student")
public class StudentController {

    // 🔥 Dummy Data (instead of DB)
    private static List<Student> students = new ArrayList<>();

    static {
        students.add(new Student(1, "Sai", "CSE"));
        students.add(new Student(2, "Ravi", "IT"));
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {

        if (id <= 0) {
            throw new InvalidInputException("Invalid Student ID");
        }

        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student not found with id " + id));
    }

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }
}