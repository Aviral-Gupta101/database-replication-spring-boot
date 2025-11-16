package com.example.database_replication.repository.read;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.database_replication.model.Student;

@Repository
public interface StudentReadRepo extends JpaRepository<Student, Integer> {
    
}
