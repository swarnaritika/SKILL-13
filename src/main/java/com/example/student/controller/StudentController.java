package com.example.student.controller;

import com.example.student.model.User;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173") // Matches Vite frontend port
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody User user) {
        service.saveUser(user);
        return ResponseEntity.ok("Signup Successful");
    }
}