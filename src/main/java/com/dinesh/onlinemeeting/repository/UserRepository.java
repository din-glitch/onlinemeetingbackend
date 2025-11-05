package com.dinesh.onlinemeeting.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.dinesh.onlinemeeting.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
    Optional<User> findByMobile(String mobile);
}
