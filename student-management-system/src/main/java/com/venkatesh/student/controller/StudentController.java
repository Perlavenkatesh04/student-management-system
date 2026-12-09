package com.venkatesh.student.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.venkatesh.student.management.model.Student;
import com.venkatesh.student.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @PostMapping
    public Student add(@RequestBody Student student) {
        return service.saveStudent(student);
    }
      @PutMapping("/{id}")
public Student update(@PathVariable Long id, @RequestBody Student student) {
    Student existing = service.getStudentById(id);
    existing.setName(student.getName());
    existing.setEmail(student.getEmail());
    existing.setCourse(student.getCourse());
    return service.saveStudent(existing);
}

    @GetMapping("/{id}")
    public Student getOne(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}