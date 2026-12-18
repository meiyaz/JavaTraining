package com.training.spring.rest;

import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class RestApisApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestApisApplication.class, args);
    }
}

record StudentDto(Long id, String name) {
}

@RestController
@RequestMapping("/students")
class StudentController {
    private final List<StudentDto> students = new ArrayList<>();

    @GetMapping
    public List<StudentDto> all() {
        return students;
    }

    @PostMapping
    public StudentDto create(@RequestBody StudentDto request) {
        StudentDto created = new StudentDto((long) (students.size() + 1), request.name());
        students.add(created);
        return created;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        students.removeIf(s -> s.id().equals(id));
        return "Deleted student " + id;
    }
}
