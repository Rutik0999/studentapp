package com.example.student_app.controller;

import com.example.student_app.model.*;
import com.example.student_app.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private PaymentRepo paymentRepo;

    // ✅ SAVE OR UPDATE STUDENT FOR LOGGED-IN USER
    @PostMapping
    public Payment saveOrUpdateStudent(@RequestBody Student student) {

        Student existing = studentRepo.findByUserId(student.getUserId());

        if (existing != null) {
            existing.setName(student.getName());
            existing.setEmail(student.getEmail());
            existing.setPhone(student.getPhone());
            existing.setAddress(student.getAddress());
            existing.setCourse(student.getCourse());
            existing.setGender(student.getGender());
            existing.setDob(student.getDob());
            existing.setQualification(student.getQualification());

            student = studentRepo.save(existing);
        } else {
            student = studentRepo.save(student);
        }

        Payment existingPayment = paymentRepo.findByStudentId(student.getId());

        if (existingPayment != null) {
            return existingPayment;
        }

        double amount = switch (student.getCourse().toLowerCase()) {
            case "java" -> 5000;
            case "flutter" -> 7000;
            case "ai" -> 10000;
            default -> 3000;
        };

        Payment p = new Payment();
        p.setStudentId(student.getId());
        p.setAmount(amount);
        p.setStatus("PENDING");

        return paymentRepo.save(p);
    }
}