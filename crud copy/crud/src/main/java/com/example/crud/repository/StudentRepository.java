package com.example.crud.repository;

import com.example.crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    Optional<Student> findByNameAndPercentage(String name, double percentage);
    List<Student> findByNameContainingIgnoreCase(String name); // Optional search
}