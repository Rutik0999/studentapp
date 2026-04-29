package com.example.student_app.repository;

import com.example.student_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Integer> {
    Student findByUserId(int userId);
}