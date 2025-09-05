package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Theater;
import com.example.bookmyshow.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@CrossOrigin(origins = "*")
public class TheaterController {
    
    @Autowired
    private TheaterService theaterService;
    
    @GetMapping
    public ResponseEntity<List<Theater>> getAllTheaters() {
        List<Theater> theaters = theaterService.getActiveTheaters();
        return ResponseEntity.ok(theaters);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Theater> getTheaterById(@PathVariable String id) {
        try {
            Theater theater = theaterService.getTheaterById(id);
            return ResponseEntity.ok(theater);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Theater> createTheater(@RequestBody Theater theater) {
        try {
            Theater createdTheater = theaterService.createTheater(theater);
            return ResponseEntity.ok(createdTheater);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Theater> updateTheater(@PathVariable String id, @RequestBody Theater theater) {
        try {
            Theater updatedTheater = theaterService.updateTheater(id, theater);
            return ResponseEntity.ok(updatedTheater);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTheater(@PathVariable String id) {
        try {
            theaterService.deleteTheater(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Theater>> searchTheaters(@RequestParam String query) {
        List<Theater> theaters = theaterService.searchTheaters(query);
        return ResponseEntity.ok(theaters);
    }
    
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Theater>> getTheatersByCity(@PathVariable String city) {
        List<Theater> theaters = theaterService.getTheatersByCity(city);
        return ResponseEntity.ok(theaters);
    }
    
    @GetMapping("/state/{state}")
    public ResponseEntity<List<Theater>> getTheatersByState(@PathVariable String state) {
        List<Theater> theaters = theaterService.getTheatersByState(state);
        return ResponseEntity.ok(theaters);
    }
    
    @GetMapping("/city/{city}/state/{state}")
    public ResponseEntity<List<Theater>> getTheatersByCityAndState(@PathVariable String city, @PathVariable String state) {
        List<Theater> theaters = theaterService.getTheatersByCityAndState(city, state);
        return ResponseEntity.ok(theaters);
    }
    
    @GetMapping("/amenities")
    public ResponseEntity<List<Theater>> getTheatersByAmenities(@RequestParam List<String> amenities) {
        List<Theater> theaters = theaterService.getTheatersByAmenities(amenities);
        return ResponseEntity.ok(theaters);
    }
}
