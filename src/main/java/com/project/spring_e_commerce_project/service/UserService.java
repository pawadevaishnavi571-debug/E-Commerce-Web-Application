package com.project.spring_e_commerce_project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.spring_e_commerce_project.entity.User;
import com.project.spring_e_commerce_project.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER USER (FIXED)
    public User register(User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(user);
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // UPDATE USER (FIXED PASSWORD ENCODING)
    public User updateUser(Long id, User user) {

        User existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setName(user.getName());
        existing.setEmail(user.getEmail());

        existing.setPassword(passwordEncoder.encode(user.getPassword()));

        return repo.save(existing);
    }

    // DELETE USER
    public String deleteUser(Long id) {

        repo.deleteById(id);

        return "User deleted successfully";
    }
}