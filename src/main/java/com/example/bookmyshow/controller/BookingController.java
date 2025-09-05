package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable String id) {
        try {
            Booking booking = bookingService.getBookingById(id);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/reference/{bookingReference}")
    public ResponseEntity<Booking> getBookingByReference(@PathVariable String bookingReference) {
        try {
            Booking booking = bookingService.getBookingByReference(bookingReference);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        try {
            Booking createdBooking = bookingService.createBooking(booking);
            return ResponseEntity.ok(createdBooking);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(@PathVariable String id, @RequestBody Booking booking) {
        try {
            Booking updatedBooking = bookingService.updateBooking(id, booking);
            return ResponseEntity.ok(updatedBooking);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUser(@PathVariable String userId) {
        List<Booking> bookings = bookingService.getBookingsByUser(userId);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/show/{showId}")
    public ResponseEntity<List<Booking>> getBookingsByShow(@PathVariable String showId) {
        List<Booking> bookings = bookingService.getBookingsByShow(showId);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Booking>> getBookingsByMovie(@PathVariable String movieId) {
        List<Booking> bookings = bookingService.getBookingsByMovie(movieId);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/theater/{theaterId}")
    public ResponseEntity<List<Booking>> getBookingsByTheater(@PathVariable String theaterId) {
        List<Booking> bookings = bookingService.getBookingsByTheater(theaterId);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/status/{bookingStatus}")
    public ResponseEntity<List<Booking>> getBookingsByStatus(@PathVariable String bookingStatus) {
        List<Booking> bookings = bookingService.getBookingsByStatus(bookingStatus);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/payment-status/{paymentStatus}")
    public ResponseEntity<List<Booking>> getBookingsByPaymentStatus(@PathVariable String paymentStatus) {
        List<Booking> bookings = bookingService.getBookingsByPaymentStatus(paymentStatus);
        return ResponseEntity.ok(bookings);
    }
    
    @GetMapping("/date-range")
    public ResponseEntity<List<Booking>> getBookingsByDateRange(@RequestParam LocalDateTime startTime, @RequestParam LocalDateTime endTime) {
        List<Booking> bookings = bookingService.getBookingsByDateRange(startTime, endTime);
        return ResponseEntity.ok(bookings);
    }
    
    @PostMapping("/{id}/cancel")
    public ResponseEntity<Booking> cancelBooking(@PathVariable String id) {
        try {
            Booking booking = bookingService.cancelBooking(id);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/{id}/confirm-payment")
    public ResponseEntity<Booking> confirmPayment(@PathVariable String id, @RequestParam String paymentMethod, @RequestParam String transactionId) {
        try {
            Booking booking = bookingService.confirmPayment(id, paymentMethod, transactionId);
            return ResponseEntity.ok(booking);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
