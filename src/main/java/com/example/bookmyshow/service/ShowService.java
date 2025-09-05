package com.example.bookmyshow.service;

import com.example.bookmyshow.model.Show;
import com.example.bookmyshow.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ShowService {
    
    @Autowired
    private ShowRepository showRepository;
    
    public Show createShow(Show show) {
        show.setCreatedAt(LocalDateTime.now());
        show.setUpdatedAt(LocalDateTime.now());
        return showRepository.save(show);
    }
    
    public Show updateShow(String id, Show showDetails) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
        
        show.setMovieId(showDetails.getMovieId());
        show.setTheaterId(showDetails.getTheaterId());
        show.setScreenName(showDetails.getScreenName());
        show.setShowDate(showDetails.getShowDate());
        show.setShowTime(showDetails.getShowTime());
        show.setEndTime(showDetails.getEndTime());
        show.setPrice(showDetails.getPrice());
        show.setShowType(showDetails.getShowType());
        show.setLanguage(showDetails.getLanguage());
        show.setSeats(showDetails.getSeats());
        show.setUpdatedAt(LocalDateTime.now());
        
        return showRepository.save(show);
    }
    
    public Show getShowById(String id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
    }
    
    public List<Show> getAllShows() {
        return showRepository.findAll();
    }
    
    public List<Show> getActiveShows() {
        return showRepository.findAllActiveShows();
    }
    
    public List<Show> getShowsByMovie(String movieId) {
        return showRepository.findByMovieId(movieId);
    }
    
    public List<Show> getShowsByTheater(String theaterId) {
        return showRepository.findByTheaterId(theaterId);
    }
    
    public List<Show> getShowsByMovieAndTheater(String movieId, String theaterId) {
        return showRepository.findByMovieIdAndTheaterId(movieId, theaterId);
    }
    
    public List<Show> getShowsByDate(LocalDate date) {
        return showRepository.findByShowDate(date);
    }
    
    public List<Show> getShowsByMovieAndDate(String movieId, LocalDate date) {
        return showRepository.findByMovieIdAndShowDate(movieId, date);
    }
    
    public List<Show> getShowsByTheaterAndDate(String theaterId, LocalDate date) {
        return showRepository.findByTheaterIdAndShowDate(theaterId, date);
    }
    
    public List<Show> getShowsByMovieTheaterAndDate(String movieId, String theaterId, LocalDate date) {
        return showRepository.findByMovieIdAndTheaterIdAndShowDate(movieId, theaterId, date);
    }
    
    public List<Show> getUpcomingShows() {
        return showRepository.findUpcomingShows(LocalDate.now());
    }
    
    public List<Show> getShowsFromTime(LocalDate date, LocalTime time) {
        return showRepository.findShowsFromTime(date, time);
    }
    
    public void deleteShow(String id) {
        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found with id: " + id));
        
        show.setActive(false);
        show.setUpdatedAt(LocalDateTime.now());
        showRepository.save(show);
    }
    
    public Show updateSeatAvailability(String showId, String seatNumber, boolean isBooked, String bookingId) {
        Show show = getShowById(showId);
        
        if (show.getSeats() != null) {
            for (Show.Seat seat : show.getSeats()) {
                if (seat.getSeatNumber().equals(seatNumber)) {
                    seat.setBooked(isBooked);
                    seat.setBookingId(bookingId);
                    break;
                }
            }
        }
        
        show.setUpdatedAt(LocalDateTime.now());
        return showRepository.save(show);
    }
    
    public void deleteAllShows() {
        showRepository.deleteAll();
    }
}
