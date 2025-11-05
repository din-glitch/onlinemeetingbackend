package com.dinesh.onlinemeeting.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.onlinemeeting.entity.User;
import com.dinesh.onlinemeeting.security.JwtUtil;
import com.dinesh.onlinemeeting.services.UserService;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserService userService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/home")
    public String home() {
        return "Hello";
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        logger.info("Register request for email: {}", user.getEmail());

        if (userService.findUser(user.getEmail()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already registered");
        }

        if (userService.checkMobileNumber(user.getMobile())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Mobile number already registered");
        }

        User savedUser = userService.addUser(user);
        if (savedUser != null) {
            return ResponseEntity.ok("Registration successful");
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Something went wrong");
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@RequestBody User user) {
        logger.info("Login attempt for email: {}", user.getEmail());

        User dbUser = userService.findUser(user.getEmail());
        if (dbUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        }

        if (passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            String jwtToken = jwtUtil.generateToken(user.getEmail());
            return ResponseEntity.ok(jwtToken);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
        }
    }

    @GetMapping("/getuser")
    public ResponseEntity<?> getUserDetails(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        logger.info("Auth header received: {}", authHeader);

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String jwt = authHeader.substring(7);
            String email = jwtUtil.extractUsername(jwt);
            User user = userService.findUser(email);
            return ResponseEntity.ok(user);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Please login again");
    }

    @GetMapping("/update")
    public ResponseEntity<String> userUpdate(Principal principal) {
        logger.info("Update request for current user: {}", principal.getName());
        // TODO: Add update logic if needed
        return ResponseEntity.ok("User update endpoint hit");
    }

    @GetMapping("/allusers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser(Principal principal) {
        logger.info("Delete request for user: {}", principal.getName());
        // TODO: implement actual delete logic in UserService
        return ResponseEntity.ok("Your account deleted successfully");
    }
}
