package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Show;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ShowRepository extends MongoRepository<Show, String> {
    
    @Query("{'movieId': ?0, 'isActive': true}")
    List<Show> findByMovieId(String movieId);
    
    @Query("{'theaterId': ?0, 'isActive': true}")
    List<Show> findByTheaterId(String theaterId);
    
    @Query("{'movieId': ?0, 'theaterId': ?1, 'isActive': true}")
    List<Show> findByMovieIdAndTheaterId(String movieId, String theaterId);
    
    @Query("{'showDate': ?0, 'isActive': true}")
    List<Show> findByShowDate(LocalDate showDate);
    
    @Query("{'movieId': ?0, 'showDate': ?1, 'isActive': true}")
    List<Show> findByMovieIdAndShowDate(String movieId, LocalDate showDate);
    
    @Query("{'theaterId': ?0, 'showDate': ?1, 'isActive': true}")
    List<Show> findByTheaterIdAndShowDate(String theaterId, LocalDate showDate);
    
    @Query("{'movieId': ?0, 'theaterId': ?1, 'showDate': ?2, 'isActive': true}")
    List<Show> findByMovieIdAndTheaterIdAndShowDate(String movieId, String theaterId, LocalDate showDate);
    
    @Query("{'showDate': {$gte: ?0}, 'isActive': true}")
    List<Show> findUpcomingShows(LocalDate date);
    
    @Query("{'showDate': ?0, 'showTime': {$gte: ?1}, 'isActive': true}")
    List<Show> findShowsFromTime(LocalDate date, LocalTime time);
    
    @Query("{'isActive': true}")
    List<Show> findAllActiveShows();
    
    @Query("{'city': ?0, 'showDate': ?1, 'isActive': true}")
    List<Show> findByCityAndShowDate(String city, LocalDate showDate);
}
