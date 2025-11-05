package com.dinesh.onlinemeeting.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dinesh.onlinemeeting.security.JwtUtil;

import io.jsonwebtoken.Claims;

@RestController
public class JwtController {

    @Autowired
    private JwtUtil jwtUtil;

    // Generate a token dynamically for testing
    @GetMapping("/generate-token")
    public String generateToken(@RequestParam String username) {
        return jwtUtil.generateToken(username);
    }

    // Extract all claims from a provided token
    @GetMapping("/get-all-claims")
    public Claims getClaims(@RequestParam String token) {
        return jwtUtil.extractAllClaims(token);
    }

    // Extract only the username from a provided token
    @GetMapping("/username-from-token")
    public String username(@RequestParam String token) {
        return jwtUtil.extractUsername(token);
    }
}
