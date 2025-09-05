package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends MongoRepository<Booking, String> {
    
    @Query("{'userId': ?0}")
    List<Booking> findByUserId(String userId);
    
    @Query("{'showId': ?0}")
    List<Booking> findByShowId(String showId);
    
    @Query("{'movieId': ?0}")
    List<Booking> findByMovieId(String movieId);
    
    @Query("{'theaterId': ?0}")
    List<Booking> findByTheaterId(String theaterId);
    
    @Query("{'userId': ?0, 'bookingStatus': ?1}")
    List<Booking> findByUserIdAndBookingStatus(String userId, String bookingStatus);
    
    @Query("{'userId': ?0, 'paymentStatus': ?1}")
    List<Booking> findByUserIdAndPaymentStatus(String userId, String paymentStatus);
    
    @Query("{'bookingStatus': ?0}")
    List<Booking> findByBookingStatus(String bookingStatus);
    
    @Query("{'paymentStatus': ?0}")
    List<Booking> findByPaymentStatus(String paymentStatus);
    
    @Query("{'bookingTime': {$gte: ?0, $lte: ?1}}")
    List<Booking> findByBookingTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
    
    @Query("{'showTime': {$gte: ?0, $lte: ?1}}")
    List<Booking> findByShowTimeBetween(LocalDateTime startTime, LocalDateTime endTime);
    
    @Query("{'bookingReference': ?0}")
    Optional<Booking> findByBookingReference(String bookingReference);
    
    @Query("{'transactionId': ?0}")
    Optional<Booking> findByTransactionId(String transactionId);
    
    @Query("{'userId': ?0, 'isActive': true}")
    List<Booking> findActiveBookingsByUserId(String userId);
}
