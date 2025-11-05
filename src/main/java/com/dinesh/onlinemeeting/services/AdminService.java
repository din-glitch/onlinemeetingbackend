package com.dinesh.onlinemeeting.services;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dinesh.onlinemeeting.repository.AdminRepository;
import com.dinesh.onlinemeeting.entity.Admin;

@Service
public class AdminService {
    private final AdminRepository adminRepository;
    
    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }
    
    public Admin adminLogin(String email) {
        return adminRepository.findByEmail(email);
    }
    
    public Admin updateAdmin(Admin admin) {
        Optional<Admin> existingAdmin = adminRepository.findById(admin.getId());
        if (existingAdmin.isPresent()) {
            Admin existing = existingAdmin.get();
            existing.setName(admin.getName());
            existing.setEmail(admin.getEmail()); 
            existing.setPassword(admin.getPassword());
            return adminRepository.save(existing);
        } else {
            return null;
        }
    }
    
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }

	public Admin findAdminByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
}
