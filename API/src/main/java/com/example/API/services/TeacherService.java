package com.example.API.services;

import com.example.API.entities.Teacher;
import com.example.API.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherService {

    TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository){
        this.teacherRepository=teacherRepository;
    }

    public List<Teacher> getAll(){
        return teacherRepository.findAll();
    }

    public String addOne(Teacher teacher){
        teacherRepository.save(teacher);
        return "Teacher Added Successfully";
    }

    public String DeleteOne(int id){
        teacherRepository.deleteById(id);
        return "Teacher Deleted";
    }


}
