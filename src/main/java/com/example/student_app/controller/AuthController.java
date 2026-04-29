package com.example.student_app.controller;

import com.example.student_app.model.User;
import com.example.student_app.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepo repo;

    // ✅ REGISTER (with duplicate check)
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        User existing = repo.findByUsername(user.getUsername());

        if (existing != null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Username already exists");
        }

        User saved = repo.save(user);
        return ResponseEntity.ok(saved);
    }

    // ✅ LOGIN (safe)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User u = repo.findByUsernameAndPassword(
                user.getUsername(),
                user.getPassword()
        );

        if (u != null) {
            return ResponseEntity.ok(u);
        } else {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid username or password");
        }
    }

    // ✅ GET USERS
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ✅ UPDATE USER (safe update)
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable int id, @RequestBody User user) {

        Optional<User> existing = repo.findById(id);

        if (existing.isPresent()) {
            User u = existing.get();
            u.setUsername(user.getUsername());
            u.setPassword(user.getPassword());

            return ResponseEntity.ok(repo.save(u));
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
    }

    // ✅ DELETE USER (safe delete)
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable int id) {

        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.ok("User deleted successfully");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("User not found");
        }
    }
}