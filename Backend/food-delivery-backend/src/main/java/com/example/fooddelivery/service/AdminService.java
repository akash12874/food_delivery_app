//package com.example.fooddelivery.service;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.example.fooddelivery.dto.AnalyticsResponse;
//import com.example.fooddelivery.model.Review;
//import com.example.fooddelivery.model.User;
//import com.example.fooddelivery.repository.OrderRepository;
//import com.example.fooddelivery.repository.ReviewRepository;
//import com.example.fooddelivery.repository.UserRepository;
//
//@Service
//public class AdminService {
//
//    @Autowired private UserRepository userRepository;
//    @Autowired private  OrderRepository orderRepository;
//    @Autowired private  ReviewRepository reviewRepository;
//    @Autowired private EmailService emailService;
//
//    public AdminService(UserRepository userRepository,
//                        OrderRepository orderRepository,
//                        ReviewRepository reviewRepository,
//                        EmailService emailService) {
//        this.userRepository = userRepository;
//        this.orderRepository = orderRepository;
//        this.reviewRepository = reviewRepository;
//        this.emailService = emailService;
//    }
//
//    public List<User> getUnverifiedUsers() {
//        return userRepository.findByIsVerified("APPROVED");
//
//    }
//    public String approveUser(Long userId) {
//        return verifyUser(userId, true);
//    }
//    public String rejectUser(Long userId) {
//        return verifyUser(userId, false);
//    }
//    private String verifyUser(Long userId, boolean status) {
//        User user = userRepository.findById(userId)
//            .orElseThrow(() -> new RuntimeException("User not found"));
//
//        user.setIsVerified(status ? "APPROVED" : "PENDING"); // ✅ Correct: pass String
//        userRepository.save(user);
//
//        return status ? "User approved successfully" : "User rejected";
//    }
//
//    public AnalyticsResponse getAnalytics() {
//        long orderCount = orderRepository.count();
//        double revenue = orderRepository.sumRevenue();
//        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(30);
//        long activeUsers = orderRepository.countDistinctCustomerEmailsInLastMonth(cutoffDate);
//
////        long activeUsers = orderRepository.countDistinctUserIdInLastMonth(null);
//
//        return new AnalyticsResponse((int) orderCount, revenue, activeUsers);
//    }
//    public List<Review> getFlaggedReviews() {
//        return reviewRepository.findByFlaggedTrue();
//    }
//
//    public String deleteReview(Long reviewId) {
//        reviewRepository.deleteById(reviewId);
//        return "Review deleted successfully";
//    }
//
//    public String unflagReview(Long reviewId) {
//        Review review = reviewRepository.findById(reviewId).orElseThrow(() -> new RuntimeException("Review not found"));
//        review.setFlagged(false);
//        reviewRepository.save(review);
//        return "Review unflagged successfully";
//    }
//}


// AdminService.java
package com.example.fooddelivery.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.fooddelivery.dto.AnalyticsResponse;
import com.example.fooddelivery.model.Review;
import com.example.fooddelivery.model.User;
import com.example.fooddelivery.repository.OrderRepository;
import com.example.fooddelivery.repository.ReviewRepository;
import com.example.fooddelivery.repository.UserRepository;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ReviewRepository reviewRepository;
    private final EmailService emailService;

    @Autowired
    public AdminService(UserRepository userRepository,
                        OrderRepository orderRepository,
                        ReviewRepository reviewRepository,
                        EmailService emailService) {
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
        this.reviewRepository = reviewRepository;
        this.emailService = emailService;
    }

    public List<User> getUnverifiedUsers() {
        return userRepository.findByIsVerified("PENDING");
    }

    public String approveUser(Long userId) {
        return verifyUser(userId, true);
    }

//    public void rejectUser(String email) {
//        User user = userRepository.findByEmail(email)
//            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
//
//        user.setIsVerified("REJECTED");  // Optional: use REJECTED status
//        userRepository.save(user);
//
//        String subject = "Your Application Was Rejected";
//        String message = "Dear " + user.getRole() + ",\n\n"
//                + "Your application to join our platform was unfortunately rejected by the admin. "
//                + "Please review your details and try again after making necessary updates.\n\n"
//                + "Thank you.";
//
//        emailService.sendEmail(user.getEmail(), subject, message);
//    }
    
    public boolean rejectUserByEmail(String email) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isPresent()) {
            userRepository.delete(optionalUser.get()); // or mark as rejected
            emailService.sendRejectionEmail(email);    // make sure this doesn't throw
            return true;
        }
        return false;
    }



//    private String verifyUser(Long userId, boolean status) {
//        User user = userRepository.findById(userId)
//            .orElseThrow(() -> new RuntimeException("User not found"));
//
//        user.setIsVerified(status ? "APPROVED" : "PENDING");
//        userRepository.save(user);
//
//        return status ? "User approved successfully" : "User rejected";
//    }
    private String verifyUser(Long userId, boolean status) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        if (status) {
            user.setIsVerified("APPROVED");
            userRepository.save(user);
            return "User approved successfully";
        } else {
            // Send rejection email
            String subject = "Application Rejected";
            String body = "Dear " + user.getName() + ",\n\nYour application has been rejected by the admin. "
                        + "Please review and modify your details, and re-submit for approval.\n\nThank you.";
            emailService.sendEmail(user.getEmail(), subject, body);
            
            // Keep status as PENDING
            user.setIsVerified("PENDING");
            userRepository.save(user);
            return "Rejection email sent";
        }
    }

    public AnalyticsResponse getAnalytics() {
        long orderCount = orderRepository.count();
        double revenue = orderRepository.sumRevenue() != null ? orderRepository.sumRevenue() : 0.0;
        LocalDateTime cutoffDate = LocalDateTime.now().minusDays(30);
        long activeUsers = orderRepository.findActiveUsersInLast30Days(cutoffDate).size();

        return new AnalyticsResponse((int) orderCount, revenue, activeUsers);
    }

    public List<Review> getFlaggedReviews() {
        return reviewRepository.findByFlaggedTrue();
    }

    public String deleteReview(Long reviewId) {
        reviewRepository.deleteById(reviewId);
        return "Review deleted successfully";
    }

    public String unflagReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new RuntimeException("Review not found"));
        review.setFlagged(false);
        reviewRepository.save(review);
        return "Review unflagged successfully";
    }
}