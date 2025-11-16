package com.example.database_replication.repository.write;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.database_replication.model.Student;

@Repository
public interface StudentWriteRepo extends JpaRepository<Student, Integer> {
    
}
