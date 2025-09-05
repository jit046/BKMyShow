package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@CrossOrigin(origins = "*")
public class ShowController {
    
    @Autowired
    private ShowService showService;
    
    @GetMapping
    public ResponseEntity<List<Show>> getAllShows() {
        List<Show> shows = showService.getActiveShows();
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable String id) {
        try {
            Show show = showService.getShowById(id);
            return ResponseEntity.ok(show);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Show> createShow(@RequestBody Show show) {
        try {
            Show createdShow = showService.createShow(show);
            return ResponseEntity.ok(createdShow);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Show> updateShow(@PathVariable String id, @RequestBody Show show) {
        try {
            Show updatedShow = showService.updateShow(id, show);
            return ResponseEntity.ok(updatedShow);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable String id) {
        try {
            showService.deleteShow(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowsByMovie(@PathVariable String movieId) {
        List<Show> shows = showService.getShowsByMovie(movieId);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/theater/{theaterId}")
    public ResponseEntity<List<Show>> getShowsByTheater(@PathVariable String theaterId) {
        List<Show> shows = showService.getShowsByTheater(theaterId);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/movie/{movieId}/theater/{theaterId}")
    public ResponseEntity<List<Show>> getShowsByMovieAndTheater(@PathVariable String movieId, @PathVariable String theaterId) {
        List<Show> shows = showService.getShowsByMovieAndTheater(movieId, theaterId);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/date/{date}")
    public ResponseEntity<List<Show>> getShowsByDate(@PathVariable LocalDate date) {
        List<Show> shows = showService.getShowsByDate(date);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/movie/{movieId}/date/{date}")
    public ResponseEntity<List<Show>> getShowsByMovieAndDate(@PathVariable String movieId, @PathVariable LocalDate date) {
        List<Show> shows = showService.getShowsByMovieAndDate(movieId, date);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/theater/{theaterId}/date/{date}")
    public ResponseEntity<List<Show>> getShowsByTheaterAndDate(@PathVariable String theaterId, @PathVariable LocalDate date) {
        List<Show> shows = showService.getShowsByTheaterAndDate(theaterId, date);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/movie/{movieId}/theater/{theaterId}/date/{date}")
    public ResponseEntity<List<Show>> getShowsByMovieTheaterAndDate(@PathVariable String movieId, @PathVariable String theaterId, @PathVariable LocalDate date) {
        List<Show> shows = showService.getShowsByMovieTheaterAndDate(movieId, theaterId, date);
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/upcoming")
    public ResponseEntity<List<Show>> getUpcomingShows() {
        List<Show> shows = showService.getUpcomingShows();
        return ResponseEntity.ok(shows);
    }
    
    @GetMapping("/time/{date}/{time}")
    public ResponseEntity<List<Show>> getShowsFromTime(@PathVariable LocalDate date, @PathVariable LocalTime time) {
        List<Show> shows = showService.getShowsFromTime(date, time);
        return ResponseEntity.ok(shows);
    }
}
