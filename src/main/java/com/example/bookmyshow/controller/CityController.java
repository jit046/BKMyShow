package com.example.bookmyshow.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cities")
public class CityController {

    @GetMapping
    public ResponseEntity<?> list() {
        List<Map<String, Object>> cities = List.of(
            Map.of("id", "c1", "name", "Mumbai"),
            Map.of("id", "c2", "name", "Delhi"),
            Map.of("id", "c3", "name", "Bengaluru"),
            Map.of("id", "c4", "name", "Hyderabad"),
            Map.of("id", "c5", "name", "Chennai")
        );
        return ResponseEntity.ok(cities);
    }
}