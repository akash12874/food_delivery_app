package com.example.fooddelivery.scheduler;

import com.example.fooddelivery.model.Review;
import com.example.fooddelivery.repository.ReviewRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ReviewMonitorJob {

    private final ReviewRepository reviewRepository;

    public ReviewMonitorJob(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Scheduled(cron = "0 0 * * * *") // every hour
    public void flagBadReviews() {
        List<Review> badReviews = reviewRepository.findByTargetTypeAndRatingLessThanEqual("RESTAURANT", 2);
        badReviews.addAll(reviewRepository.findByTargetTypeAndRatingLessThanEqual("DELIVERY", 2));

        for (Review review : badReviews) {
            review.setFlagged(true);
        }

        reviewRepository.saveAll(badReviews);
    }
}
