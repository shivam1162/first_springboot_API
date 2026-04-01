package com.example.API.controller;
import com.example.API.entities.Teacher;
import com.example.API.services.TeacherService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class TeacherController {
    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService){
        this.teacherService=teacherService;
    }
    @GetMapping("/teacher")
    List<Teacher> viewTeacher(){
        return teacherService.getAll();
    }
    @PostMapping("/teacher")
    String addTeacher(@RequestBody Teacher teacher)
    {
        return teacherService.addOne(teacher);
    }
    @DeleteMapping("/teacher/{id}")
    String deleteTeacher(@PathVariable int id)
    {
        return teacherService.DeleteOne(id);
    }
}
