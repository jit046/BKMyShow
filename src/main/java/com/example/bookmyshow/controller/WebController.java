package com.example.bookmyshow.controller;

import com.example.bookmyshow.model.*;
import com.example.bookmyshow.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Controller
public class WebController {
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private TheaterService theaterService;
    
    @Autowired
    private ShowService showService;
    
    @Autowired
    private BookingService bookingService;
    
    @Autowired
    private ReviewService reviewService;
    
    @GetMapping("/")
    public String home(Model model) {
        List<Movie> movies = movieService.getActiveMovies();
        List<Theater> theaters = theaterService.getActiveTheaters();
        List<Show> upcomingShows = showService.getUpcomingShows();
        
        model.addAttribute("movies", movies);
        model.addAttribute("theaters", theaters);
        model.addAttribute("upcomingShows", upcomingShows);
        return "index";
    }
    
    @GetMapping("/movies")
    public String movies(Model model) {
        List<Movie> movies = movieService.getActiveMovies();
        model.addAttribute("movies", movies);
        return "movies";
    }
    
    @GetMapping("/movies/{id}")
    public String movieDetails(@PathVariable String id, Model model) {
        Movie movie = movieService.getMovieById(id);
        List<Review> reviews = reviewService.getReviewsByMovie(id);
        double averageRating = reviewService.getAverageRatingForMovie(id);
        
        model.addAttribute("movie", movie);
        model.addAttribute("reviews", reviews);
        model.addAttribute("averageRating", averageRating);
        return "movie-details";
    }
    
    @GetMapping("/theaters")
    public String theaters(Model model) {
        List<Theater> theaters = theaterService.getActiveTheaters();
        model.addAttribute("theaters", theaters);
        return "theaters";
    }
    
    @GetMapping("/theaters/{id}")
    public String theaterDetails(@PathVariable String id, Model model) {
        Theater theater = theaterService.getTheaterById(id);
        model.addAttribute("theater", theater);
        return "theater-details";
    }
    
    @GetMapping("/shows")
    public String shows(@RequestParam(required = false) String movieId,
                       @RequestParam(required = false) String theaterId,
                       @RequestParam(required = false) String date,
                       Model model) {
        List<Show> shows;
        LocalDate showDate = date != null ? LocalDate.parse(date) : LocalDate.now();
        
        if (movieId != null && theaterId != null) {
            shows = showService.getShowsByMovieTheaterAndDate(movieId, theaterId, showDate);
        } else if (movieId != null) {
            shows = showService.getShowsByMovieAndDate(movieId, showDate);
        } else if (theaterId != null) {
            shows = showService.getShowsByTheaterAndDate(theaterId, showDate);
        } else {
            shows = showService.getShowsByDate(showDate);
        }
        
        model.addAttribute("shows", shows);
        model.addAttribute("selectedDate", showDate);
        return "shows";
    }
    
    @GetMapping("/shows/{id}")
    public String showDetails(@PathVariable String id, Model model) {
        Show show = showService.getShowById(id);
        model.addAttribute("show", show);
        return "show-details";
    }
    
    @GetMapping("/booking/{showId}")
    public String booking(@PathVariable String showId, Model model) {
        Show show = showService.getShowById(showId);
        model.addAttribute("show", show);
        return "booking";
    }
    
    @PostMapping("/booking")
    public String createBooking(@ModelAttribute Booking booking, Model model) {
        try {
            Booking savedBooking = bookingService.createBooking(booking);
            model.addAttribute("booking", savedBooking);
            return "booking-confirmation";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "booking-error";
        }
    }
    
    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {
        List<Movie> movies = movieService.searchMovies(query);
        List<Theater> theaters = theaterService.searchTheaters(query);
        
        model.addAttribute("movies", movies);
        model.addAttribute("theaters", theaters);
        model.addAttribute("query", query);
        return "search-results";
    }
    
    @GetMapping("/about")
    public String about() {
        return "about";
    }
    
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}
