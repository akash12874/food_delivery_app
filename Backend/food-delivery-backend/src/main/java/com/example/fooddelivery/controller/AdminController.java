package com.example.fooddelivery.controller;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.fooddelivery.dto.AnalyticsResponse;
import com.example.fooddelivery.model.Review;
import com.example.fooddelivery.model.User;
import com.example.fooddelivery.repository.UserRepository;
import com.example.fooddelivery.service.AdminService;
import com.example.fooddelivery.service.EmailService;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final UserRepository userRepository;        // ✅ Inject user repo
    private final EmailService emailService;            // ✅ Inject email service

    public AdminController(AdminService adminService, 
                           UserRepository userRepository,
                           EmailService emailService) {
        this.adminService = adminService;
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    @GetMapping("/pending-users")
    public List<User> getPendingUsers() {
        return adminService.getUnverifiedUsers();
    }

    @PostMapping("/approve/{userId}")
    public String approveUser(@PathVariable Long userId) {
        return adminService.approveUser(userId);
    }

    @PutMapping("/reject-user/{email}")
    public ResponseEntity<?> rejectUser(@PathVariable String email) {
        try {
            Optional<User> userOpt = userRepository.findByEmail(email);
            if (userOpt.isPresent()) {
                User user = userOpt.get();
                user.setIsVerified("REJECTED");   // ✅ Logical soft rejection
                userRepository.save(user);

                emailService.sendRejectionEmail(email);
                return ResponseEntity.ok("User rejected successfully");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Collections.singletonMap("message", "User not found"));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("message", e.getMessage()));
        }
    }

    @GetMapping("/analytics")
    public AnalyticsResponse getAnalytics() {
        return adminService.getAnalytics();
    }

    @GetMapping("/reviews/flagged")
    public List<Review> getFlaggedReviews() {
        return adminService.getFlaggedReviews();
    }

    @DeleteMapping("/review/{reviewId}")
    public String deleteReview(@PathVariable Long reviewId) {
        return adminService.deleteReview(reviewId);
    }

    @PostMapping("/review/{reviewId}/unflag")
    public String unflagReview(@PathVariable Long reviewId) {
        return adminService.unflagReview(reviewId);
    }
}
