package com.example.fooddelivery.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.model.DeliveryProfile;

public interface DeliveryProfileRepository extends JpaRepository<DeliveryProfile, Long> {
    Optional<DeliveryProfile> findByUserId(Long userId);
}
