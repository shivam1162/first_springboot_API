package com.example.API.controller;
import com.example.API.entities.Student;
import com.example.API.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/student")
    List<Student> viewStudent(){
        return studentService.getAll();
    }

    @PostMapping("/student")
    Student addStudent(@RequestBody Student student)
    {
        return studentService.saveStudent(student);
    }
    @DeleteMapping("/student/{id}")
    String deleteStudent(@PathVariable int id)
    {
         return studentService.delStudent(id);
    }
}
