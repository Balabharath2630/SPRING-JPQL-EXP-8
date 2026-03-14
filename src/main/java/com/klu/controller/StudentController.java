package com.klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.entity.Student;
import com.klu.repository.StudentRepository;

@RestController
public class StudentController {

    @Autowired
    StudentRepository repo;

    @PostMapping("/add")
    public Student addStudent(@RequestBody Student student) {
        return repo.save(student);
    }

    @GetMapping("/course/{course}")
    public List<Student> getByCourse(@PathVariable String course) {
        return repo.findByCourse(course);
    }

    @GetMapping("/marks/{marks}")
    public List<Student> getByMarks(@PathVariable int marks) {
        return repo.findStudentsWithMarksGreaterThan(marks);
    }
}
