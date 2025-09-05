package com.example.bookmyshow.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Document(collection = "shows")
public class Show {
    @Id
    private String id;
    
    @NotBlank(message = "Movie ID is required")
    @Indexed
    private String movieId;
    
    @NotBlank(message = "Theater ID is required")
    @Indexed
    private String theaterId;
    
    @NotBlank(message = "Screen name is required")
    private String screenName;
    
    @NotNull(message = "Show date is required")
    @Indexed
    private LocalDate showDate;
    
    @NotNull(message = "Show time is required")
    private LocalTime showTime;
    
    @NotNull(message = "End time is required")
    private LocalTime endTime;
    
    @NotNull(message = "Price is required")
    @Min(value = 100, message = "Price must be at least 100")
    @Max(value = 2000, message = "Price must not exceed 2000")
    private Double price;
    
    private String showType; // 2D, 3D, IMAX, etc.
    private String language;
    private List<Seat> seats;
    private boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Inner class for Seat
    public static class Seat {
        @NotBlank(message = "Seat number is required")
        private String seatNumber;
        
        @NotBlank(message = "Seat type is required")
        private String seatType; // Standard, Premium, VIP, etc.
        
        private boolean isBooked = false;
        private String bookingId;
        private Double price;
        
        // Constructors
        public Seat() {}
        
        public Seat(String seatNumber, String seatType, Double price) {
            this.seatNumber = seatNumber;
            this.seatType = seatType;
            this.price = price;
        }
        
        // Getters and Setters
        public String getSeatNumber() {
            return seatNumber;
        }
        
        public void setSeatNumber(String seatNumber) {
            this.seatNumber = seatNumber;
        }
        
        public String getSeatType() {
            return seatType;
        }
        
        public void setSeatType(String seatType) {
            this.seatType = seatType;
        }
        
        public boolean isBooked() {
            return isBooked;
        }
        
        public void setBooked(boolean booked) {
            isBooked = booked;
        }
        
        public String getBookingId() {
            return bookingId;
        }
        
        public void setBookingId(String bookingId) {
            this.bookingId = bookingId;
        }
        
        public Double getPrice() {
            return price;
        }
        
        public void setPrice(Double price) {
            this.price = price;
        }
    }
    
    // Constructors
    public Show() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Show(String movieId, String theaterId, String screenName, 
               LocalDate showDate, LocalTime showTime, LocalTime endTime, 
               Double price, String showType, String language) {
        this();
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.screenName = screenName;
        this.showDate = showDate;
        this.showTime = showTime;
        this.endTime = endTime;
        this.price = price;
        this.showType = showType;
        this.language = language;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getMovieId() {
        return movieId;
    }
    
    public void setMovieId(String movieId) {
        this.movieId = movieId;
    }
    
    public String getTheaterId() {
        return theaterId;
    }
    
    public void setTheaterId(String theaterId) {
        this.theaterId = theaterId;
    }
    
    public String getScreenName() {
        return screenName;
    }
    
    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }
    
    public LocalDate getShowDate() {
        return showDate;
    }
    
    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }
    
    public LocalTime getShowTime() {
        return showTime;
    }
    
    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }
    
    public LocalTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
    
    public Double getPrice() {
        return price;
    }
    
    public void setPrice(Double price) {
        this.price = price;
    }
    
    public String getShowType() {
        return showType;
    }
    
    public void setShowType(String showType) {
        this.showType = showType;
    }
    
    public String getLanguage() {
        return language;
    }
    
    public void setLanguage(String language) {
        this.language = language;
    }
    
    public List<Seat> getSeats() {
        return seats;
    }
    
    public void setSeats(List<Seat> seats) {
        this.seats = seats;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
