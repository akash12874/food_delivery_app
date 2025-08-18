package com.example.fooddelivery.repository;

import com.example.fooddelivery.model.User;
import com.example.fooddelivery.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomUserRepository extends JpaRepository<User, Long> {
    List<User> findByIsVerified(String isVerified);
    List<User> findByRoleAndIsVerified(Role role, String isVerified);
    List<User> findByRole(Role role);
}
