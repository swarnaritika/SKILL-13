package com.example.student.service;

import org.springframework.stereotype.Service;
import com.example.student.model.User;

@Service
public class StudentService {
    // This handles the logic for the signup process
    public User saveUser(User user) {
        // In a real app, you would call a repository here: return userRepository.save(user);
        return user; 
    }
}