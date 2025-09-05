package com.example.bookmyshow.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "theaters")
public class Theater {
    @Id
    private String id;
    
    @NotBlank(message = "Theater name is required")
    @Indexed
    private String name;
    
    @NotBlank(message = "Address is required")
    private String address;
    
    @NotBlank(message = "City is required")
    @Indexed
    private String city;
    
    @NotBlank(message = "State is required")
    private String state;
    
    @NotBlank(message = "Pincode is required")
    private String pincode;
    
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
    
    private String email;
    private String website;
    private List<String> amenities; // AC, Parking, Food Court, etc.
    private List<Screen> screens;
    private boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Inner class for Screen
    public static class Screen {
        @NotBlank(message = "Screen name is required")
        private String name;
        
        @NotNull(message = "Capacity is required")
        @Min(value = 50, message = "Capacity must be at least 50")
        @Max(value = 500, message = "Capacity must not exceed 500")
        private Integer capacity;
        
        private String screenType; // 2D, 3D, IMAX, etc.
        private List<String> features; // Dolby, 4K, etc.
        
        // Constructors
        public Screen() {}
        
        public Screen(String name, Integer capacity, String screenType) {
            this.name = name;
            this.capacity = capacity;
            this.screenType = screenType;
        }
        
        // Getters and Setters
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public Integer getCapacity() {
            return capacity;
        }
        
        public void setCapacity(Integer capacity) {
            this.capacity = capacity;
        }
        
        public String getScreenType() {
            return screenType;
        }
        
        public void setScreenType(String screenType) {
            this.screenType = screenType;
        }
        
        public List<String> getFeatures() {
            return features;
        }
        
        public void setFeatures(List<String> features) {
            this.features = features;
        }
    }
    
    // Constructors
    public Theater() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Theater(String name, String address, String city, String state, 
                  String pincode, String phoneNumber) {
        this();
        this.name = name;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getPincode() {
        return pincode;
    }
    
    public void setPincode(String pincode) {
        this.pincode = pincode;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getWebsite() {
        return website;
    }
    
    public void setWebsite(String website) {
        this.website = website;
    }
    
    public List<String> getAmenities() {
        return amenities;
    }
    
    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }
    
    public List<Screen> getScreens() {
        return screens;
    }
    
    public void setScreens(List<Screen> screens) {
        this.screens = screens;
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
