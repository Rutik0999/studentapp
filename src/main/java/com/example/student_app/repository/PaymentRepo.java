package com.example.student_app.repository;

import com.example.student_app.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepo extends JpaRepository<Payment, Integer> {
    Payment findByStudentId(int studentId);
}