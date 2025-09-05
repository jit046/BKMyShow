package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Theater;
import com.example.bookmyshow.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TheaterService {
    
    @Autowired
    private TheaterRepository theaterRepository;
    
    public Theater createTheater(Theater theater) {
        theater.setCreatedAt(LocalDateTime.now());
        theater.setUpdatedAt(LocalDateTime.now());
        return theaterRepository.save(theater);
    }
    
    public Theater updateTheater(String id, Theater theaterDetails) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater not found with id: " + id));
        
        theater.setName(theaterDetails.getName());
        theater.setAddress(theaterDetails.getAddress());
        theater.setCity(theaterDetails.getCity());
        theater.setState(theaterDetails.getState());
        theater.setPincode(theaterDetails.getPincode());
        theater.setPhoneNumber(theaterDetails.getPhoneNumber());
        theater.setEmail(theaterDetails.getEmail());
        theater.setWebsite(theaterDetails.getWebsite());
        theater.setAmenities(theaterDetails.getAmenities());
        theater.setScreens(theaterDetails.getScreens());
        theater.setUpdatedAt(LocalDateTime.now());
        
        return theaterRepository.save(theater);
    }
    
    public Theater getTheaterById(String id) {
        return theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater not found with id: " + id));
    }
    
    public List<Theater> getAllTheaters() {
        return theaterRepository.findAll();
    }
    
    public List<Theater> getActiveTheaters() {
        return theaterRepository.findAllActiveTheaters();
    }
    
    public List<Theater> searchTheaters(String searchTerm) {
        return theaterRepository.searchTheaters(searchTerm);
    }
    
    public List<Theater> getTheatersByCity(String city) {
        return theaterRepository.findByCity(city);
    }
    
    public List<Theater> getTheatersByState(String state) {
        return theaterRepository.findByState(state);
    }
    
    public List<Theater> getTheatersByCityAndState(String city, String state) {
        return theaterRepository.findByCityAndState(city, state);
    }
    
    public List<Theater> getTheatersByAmenities(List<String> amenities) {
        return theaterRepository.findByAmenitiesIn(amenities);
    }
    
    public void deleteTheater(String id) {
        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theater not found with id: " + id));
        
        theater.setActive(false);
        theater.setUpdatedAt(LocalDateTime.now());
        theaterRepository.save(theater);
    }
    
    public void deleteAllTheaters() {
        theaterRepository.deleteAll();
    }
}
