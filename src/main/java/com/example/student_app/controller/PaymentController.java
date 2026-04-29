package com.example.student_app.controller;

import com.example.student_app.model.Payment;
import com.example.student_app.repository.PaymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    @Autowired
    private PaymentRepo repo;

    @PutMapping("/pay/{id}")
    public Object pay(@PathVariable int id) {

        Payment p = repo.findById(id).orElse(null);

        if (p == null) {
            return "Payment not found";
        }

        if ("SUCCESS".equalsIgnoreCase(p.getStatus())) {
            return "Payment already done";
        }

        p.setStatus("SUCCESS");
        return repo.save(p);
    }
}