package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Review;
import com.example.bookmyshow.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    public Review createReview(Review review) {
        // Check if user has already reviewed this movie
        Optional<Review> existingReview = reviewRepository.findByMovieIdAndUserId(review.getMovieId(), review.getUserId());
        if (existingReview.isPresent()) {
            throw new RuntimeException("User has already reviewed this movie");
        }
        
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(LocalDateTime.now());
        return reviewRepository.save(review);
    }
    
    public Review updateReview(String id, Review reviewDetails) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        
        review.setReviewText(reviewDetails.getReviewText());
        review.setRating(reviewDetails.getRating());
        review.setUpdatedAt(LocalDateTime.now());
        
        return reviewRepository.save(review);
    }
    
    public Review getReviewById(String id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
    }
    
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }
    
    public List<Review> getActiveReviews() {
        return reviewRepository.findAllActiveReviews();
    }
    
    public List<Review> getReviewsByMovie(String movieId) {
        return reviewRepository.findActiveReviewsByMovieId(movieId);
    }
    
    public List<Review> getReviewsByUser(String userId) {
        return reviewRepository.findByUserId(userId);
    }
    
    public List<Review> getReviewsByRating(Integer minRating) {
        return reviewRepository.findByRatingGreaterThanEqual(minRating);
    }
    
    public List<Review> getReviewsByMovieAndRating(String movieId, Integer minRating) {
        return reviewRepository.findByMovieIdAndRatingGreaterThanEqual(movieId, minRating);
    }
    
    public void deleteReview(String id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        
        review.setActive(false);
        review.setUpdatedAt(LocalDateTime.now());
        reviewRepository.save(review);
    }
    
    public double getAverageRatingForMovie(String movieId) {
        List<Review> reviews = reviewRepository.findActiveReviewsByMovieId(movieId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        
        double sum = reviews.stream().mapToInt(Review::getRating).sum();
        return sum / reviews.size();
    }
}
