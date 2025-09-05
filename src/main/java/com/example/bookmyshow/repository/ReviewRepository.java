package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReviewRepository extends MongoRepository<Review, String> {
    
    @Query("{'movieId': ?0, 'isActive': true}")
    List<Review> findByMovieId(String movieId);
    
    @Query("{'userId': ?0, 'isActive': true}")
    List<Review> findByUserId(String userId);
    
    @Query("{'movieId': ?0, 'userId': ?1, 'isActive': true}")
    Optional<Review> findByMovieIdAndUserId(String movieId, String userId);
    
    @Query("{'rating': {$gte: ?0}, 'isActive': true}")
    List<Review> findByRatingGreaterThanEqual(Integer minRating);
    
    @Query("{'rating': {$lte: ?0}, 'isActive': true}")
    List<Review> findByRatingLessThanEqual(Integer maxRating);
    
    @Query("{'movieId': ?0, 'rating': {$gte: ?1}, 'isActive': true}")
    List<Review> findByMovieIdAndRatingGreaterThanEqual(String movieId, Integer minRating);
    
    @Query("{'isActive': true}")
    List<Review> findAllActiveReviews();
    
    @Query("{'movieId': ?0, 'isActive': true}")
    List<Review> findActiveReviewsByMovieId(String movieId);
}
