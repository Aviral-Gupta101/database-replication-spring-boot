package com.example.database_replication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.database_replication.model.Student;
import com.example.database_replication.repository.read.StudentReadRepo;
import com.example.database_replication.repository.write.StudentWriteRepo;

@Service
public class StudentService {

    @Autowired
    StudentReadRepo readRepo;

    @Autowired
    StudentWriteRepo writeRepo;

    public StudentService(){}

    public Student addStudent(String name){

        Student student = new Student();
        student.setName(name);

        var save = writeRepo.save(student);

        return save;
    }

    public List<Student> getAllStudent(){
        return readRepo.findAll();
    }
    
}
