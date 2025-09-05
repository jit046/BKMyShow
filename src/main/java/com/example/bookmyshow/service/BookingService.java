package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Booking;
import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private ShowService showService;
    
    public Booking createBooking(Booking booking) {
        // Validate seat availability
        Show show = showService.getShowById(booking.getShowId());
        if (show.getSeats() != null) {
            for (String seatNumber : booking.getSeatNumbers()) {
                boolean seatAvailable = show.getSeats().stream()
                        .anyMatch(seat -> seat.getSeatNumber().equals(seatNumber) && !seat.isBooked());
                if (!seatAvailable) {
                    throw new RuntimeException("Seat " + seatNumber + " is not available");
                }
            }
        }
        
        // Generate booking reference
        booking.setBookingReference("BMS" + System.currentTimeMillis());
        
        // Set booking time
        booking.setBookingTime(LocalDateTime.now());
        
        // Create booking
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUpdatedAt(LocalDateTime.now());
        Booking savedBooking = bookingRepository.save(booking);
        
        // Update seat availability
        for (String seatNumber : booking.getSeatNumbers()) {
            showService.updateSeatAvailability(booking.getShowId(), seatNumber, true, savedBooking.getId());
        }
        
        return savedBooking;
    }
    
    public Booking updateBooking(String id, Booking bookingDetails) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
        
        booking.setSeatNumbers(bookingDetails.getSeatNumbers());
        booking.setTotalAmount(bookingDetails.getTotalAmount());
        booking.setBookingStatus(bookingDetails.getBookingStatus());
        booking.setPaymentStatus(bookingDetails.getPaymentStatus());
        booking.setPaymentMethod(bookingDetails.getPaymentMethod());
        booking.setTransactionId(bookingDetails.getTransactionId());
        booking.setUpdatedAt(LocalDateTime.now());
        
        return bookingRepository.save(booking);
    }
    
    public Booking getBookingById(String id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }
    
    public Booking getBookingByReference(String bookingReference) {
        return bookingRepository.findByBookingReference(bookingReference)
                .orElseThrow(() -> new RuntimeException("Booking not found with reference: " + bookingReference));
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByUser(String userId) {
        return bookingRepository.findByUserId(userId);
    }
    
    public List<Booking> getBookingsByShow(String showId) {
        return bookingRepository.findByShowId(showId);
    }
    
    public List<Booking> getBookingsByMovie(String movieId) {
        return bookingRepository.findByMovieId(movieId);
    }
    
    public List<Booking> getBookingsByTheater(String theaterId) {
        return bookingRepository.findByTheaterId(theaterId);
    }
    
    public List<Booking> getBookingsByStatus(String bookingStatus) {
        return bookingRepository.findByBookingStatus(bookingStatus);
    }
    
    public List<Booking> getBookingsByPaymentStatus(String paymentStatus) {
        return bookingRepository.findByPaymentStatus(paymentStatus);
    }
    
    public List<Booking> getBookingsByDateRange(LocalDateTime startTime, LocalDateTime endTime) {
        return bookingRepository.findByBookingTimeBetween(startTime, endTime);
    }
    
    public Booking cancelBooking(String id) {
        Booking booking = getBookingById(id);
        
        if (!"CONFIRMED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Only confirmed bookings can be cancelled");
        }
        
        booking.setBookingStatus("CANCELLED");
        booking.setUpdatedAt(LocalDateTime.now());
        
        // Release seats
        Show show = showService.getShowById(booking.getShowId());
        if (show.getSeats() != null) {
            for (String seatNumber : booking.getSeatNumbers()) {
                showService.updateSeatAvailability(booking.getShowId(), seatNumber, false, null);
            }
        }
        
        return bookingRepository.save(booking);
    }
    
    public Booking confirmPayment(String id, String paymentMethod, String transactionId) {
        Booking booking = getBookingById(id);
        
        booking.setPaymentStatus("COMPLETED");
        booking.setPaymentMethod(paymentMethod);
        booking.setTransactionId(transactionId);
        booking.setUpdatedAt(LocalDateTime.now());
        
        return bookingRepository.save(booking);
    }
}
