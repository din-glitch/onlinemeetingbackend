package com.dinesh.onlinemeeting.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.dinesh.onlinemeeting.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
    Admin findByEmail(String email);
}
