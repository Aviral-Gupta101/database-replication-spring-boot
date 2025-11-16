package com.example.database_replication.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.database_replication.model.Student;
import com.example.database_replication.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class AppControler {

    @Autowired
    StudentService service;
    
    @GetMapping("/all")
    public ResponseEntity<?> getAllStudents() {
        
        return ResponseEntity.ok(service.getAllStudent());
    }

    @GetMapping("/add")
    public ResponseEntity<?>  getMethodName(@RequestParam String name) {
        
        Student student = service.addStudent(name);

        return ResponseEntity.ok(student);
    }
    
    
}
