package com.example.API.services;

import com.example.API.entities.Student;
import com.example.API.repositories.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getAll(){
        return studentRepository.findAll();
    }

    public String delStudent(int id){
        if(studentRepository.existsById(id)){
          studentRepository.deleteById(id);
          return "Deletion Successful";
        }
        else{
            return "NOT FOUND";
        }

    }
}
