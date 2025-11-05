package com.dinesh.onlinemeeting.controller;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.dinesh.onlinemeeting.entity.Admin;
import com.dinesh.onlinemeeting.security.JwtUtil;
import com.dinesh.onlinemeeting.services.AdminService;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    private final AdminService adminService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AdminController(AdminService adminService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.adminService = adminService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> adminLogin(@RequestBody Admin admin) {
        Admin adminInDb = adminService.findAdminByEmail(admin.getEmail());

        if (adminInDb == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email not found");
        }

        if (!passwordEncoder.matches(admin.getPassword(), adminInDb.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect password");
        }

        String jwtToken = jwtUtil.generateToken(admin.getEmail());
        return ResponseEntity.ok(jwtToken);
    }

    @GetMapping("/get-admin")
    public ResponseEntity<?> getAdminData(Principal principal) {
        String currentUser = principal.getName();
        Admin admin = adminService.findAdminByEmail(currentUser);
        if (admin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
        return ResponseEntity.ok(admin);
    }

    @PutMapping("/update-password")
    public ResponseEntity<?> updatePassword(@RequestBody Admin admin) {
        Admin dbAdmin = adminService.findAdminByEmail(admin.getEmail());

        if (dbAdmin == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Please Enter Valid Email");
        }

        dbAdmin.setPassword(passwordEncoder.encode(admin.getPassword()));
        return ResponseEntity.ok(adminService.saveAdmin(dbAdmin));
    }

    @PostMapping("/update")
    public ResponseEntity<?> updateAdmin(@RequestBody Admin admin) {
        Admin updated = adminService.updateAdmin(admin);
        if (updated != null) {
            return ResponseEntity.ok("Updated Successfully");
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Something Went Wrong");
        }
    }
}
