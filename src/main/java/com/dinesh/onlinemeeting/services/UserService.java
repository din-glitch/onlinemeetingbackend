package com.dinesh.onlinemeeting.services;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.dinesh.onlinemeeting.repository.UserRepository;
import com.dinesh.onlinemeeting.entity.User;

@Service
public class UserService {
    
    private final UserRepository userRepository; 
    private final PasswordEncoder passwordEncoder; 
    
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    public User addUser(User user) {
        System.out.println(user.toString());
        
        // Prevent duplicate email registration
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return null; // Or throw exception
        }
        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return userRepository.save(user);
    }
    
    public User findUser(String email) {
        return userRepository.findByEmail(email);
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public boolean checkMobileNumber(String mobile) {
        return userRepository.findByMobile(mobile).isPresent();
    }
}
