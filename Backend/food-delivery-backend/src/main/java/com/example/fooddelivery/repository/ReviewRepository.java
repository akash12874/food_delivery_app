package com.example.fooddelivery.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fooddelivery.model.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByFlagged(boolean flagged);
    
    List<Review> findByFlaggedTrue();
    List<Review> findByTargetTypeAndRatingLessThanEqual(String targetType, int rating);
}
