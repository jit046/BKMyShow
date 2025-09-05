package com.example.bookmyshow.repository;

import com.example.bookmyshow.model.Movie;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends MongoRepository<Movie, String> {
    
    @Query("{'title': {$regex: ?0, $options: 'i'}, 'isActive': true}")
    List<Movie> findByTitleContainingIgnoreCase(String title);
    
    @Query("{'genre': ?0, 'isActive': true}")
    List<Movie> findByGenre(String genre);
    
    @Query("{'language': ?0, 'isActive': true}")
    List<Movie> findByLanguage(String language);
    
    @Query("{'city': ?0, 'isActive': true}")
    List<Movie> findByCity(String city);
    
    @Query("{'releaseDate': {$gte: ?0}, 'isActive': true}")
    List<Movie> findUpcomingMovies(LocalDate date);
    
    @Query("{'releaseDate': {$lte: ?0}, 'isActive': true}")
    List<Movie> findReleasedMovies(LocalDate date);
    
    @Query("{'isActive': true}")
    List<Movie> findAllActiveMovies();
    
    @Query("{'userRating': {$gte: ?0}, 'isActive': true}")
    List<Movie> findMoviesByMinRating(Double minRating);
    
    @Query("{'$or': [{'title': {$regex: ?0, $options: 'i'}}, {'genre': {$regex: ?0, $options: 'i'}}, {'director': {$regex: ?0, $options: 'i'}}], 'isActive': true}")
    List<Movie> searchMovies(String searchTerm);
}
