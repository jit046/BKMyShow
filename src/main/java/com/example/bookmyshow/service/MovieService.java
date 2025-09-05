package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Movie;
import com.example.bookmyshow.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {
    
    @Autowired
    private MovieRepository movieRepository;
    
    public Movie createMovie(Movie movie) {
        movie.setCreatedAt(LocalDateTime.now());
        movie.setUpdatedAt(LocalDateTime.now());
        return movieRepository.save(movie);
    }
    
    public Movie updateMovie(String id, Movie movieDetails) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        movie.setTitle(movieDetails.getTitle());
        movie.setDescription(movieDetails.getDescription());
        movie.setGenre(movieDetails.getGenre());
        movie.setLanguage(movieDetails.getLanguage());
        movie.setDuration(movieDetails.getDuration());
        movie.setReleaseDate(movieDetails.getReleaseDate());
        movie.setDirector(movieDetails.getDirector());
        movie.setCast(movieDetails.getCast());
        movie.setPosterUrl(movieDetails.getPosterUrl());
        movie.setTrailerUrl(movieDetails.getTrailerUrl());
        movie.setRating(movieDetails.getRating());
        movie.setImdbRating(movieDetails.getImdbRating());
        movie.setUpdatedAt(LocalDateTime.now());
        
        return movieRepository.save(movie);
    }
    
    public Movie getMovieById(String id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
    }
    
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }
    
    public List<Movie> getActiveMovies() {
        return movieRepository.findAllActiveMovies();
    }
    
    public List<Movie> searchMovies(String searchTerm) {
        return movieRepository.searchMovies(searchTerm);
    }
    
    public List<Movie> getMoviesByGenre(String genre) {
        return movieRepository.findByGenre(genre);
    }
    
    public List<Movie> getMoviesByLanguage(String language) {
        return movieRepository.findByLanguage(language);
    }
    
    public List<Movie> getUpcomingMovies() {
        return movieRepository.findUpcomingMovies(LocalDate.now());
    }
    
    public List<Movie> getReleasedMovies() {
        return movieRepository.findReleasedMovies(LocalDate.now());
    }
    
    public List<Movie> getMoviesByMinRating(Double minRating) {
        return movieRepository.findMoviesByMinRating(minRating);
    }
    
    public void deleteMovie(String id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        movie.setActive(false);
        movie.setUpdatedAt(LocalDateTime.now());
        movieRepository.save(movie);
    }
    
    public void deleteAllMovies() {
        movieRepository.deleteAll();
    }
    
    public Movie updateMovieRating(String id, Double userRating) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + id));
        
        if (movie.getUserRating() == null) {
            movie.setUserRating(userRating);
            movie.setTotalRatings(1);
        } else {
            int totalRatings = movie.getTotalRatings() != null ? movie.getTotalRatings() : 0;
            double currentRating = movie.getUserRating();
            double newRating = ((currentRating * totalRatings) + userRating) / (totalRatings + 1);
            movie.setUserRating(newRating);
            movie.setTotalRatings(totalRatings + 1);
        }
        
        movie.setUpdatedAt(LocalDateTime.now());
        return movieRepository.save(movie);
    }
}
