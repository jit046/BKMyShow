package com.example.bookmyshow.service;

import com.example.bookmyshow.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private MovieService movieService;
    
    @Autowired
    private TheaterService theaterService;
    
    @Autowired
    private ShowService showService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        initializeData();
    }
    
    private void initializeData() {
        // Force recreation of all data for development
        System.out.println("Initializing fresh data...");
        
        // Clear existing data
        movieService.deleteAllMovies();
        theaterService.deleteAllTheaters();
        showService.deleteAllShows();
        userService.deleteAllUsers();
        
        // Create fresh data
        createUsers();
        createMovies();
        createTheaters();
        createShows();
        
        System.out.println("Data initialization completed!");
    }
    
    private void createUsers() {
        // Create admin user
        User admin = new User();
        admin.setName("Admin User");
        admin.setEmail("admin@bookmyshow.com");
        admin.setPassword("admin123");
        admin.setPhoneNumber("9876543210");
        admin.setAddress("123 Admin Street");
        admin.setCity("Mumbai");
        admin.setState("Maharashtra");
        admin.setPincode("400001");
        admin.setRoles(Arrays.asList("ADMIN", "USER"));
        userService.createUser(admin);
        
        // Create regular users
        User user1 = new User();
        user1.setName("John Doe");
        user1.setEmail("john@example.com");
        user1.setPassword("password123");
        user1.setPhoneNumber("9876543211");
        user1.setAddress("456 User Street");
        user1.setCity("Mumbai");
        user1.setState("Maharashtra");
        user1.setPincode("400002");
        userService.createUser(user1);
        
        User user2 = new User();
        user2.setName("Jane Smith");
        user2.setEmail("jane@example.com");
        user2.setPassword("password123");
        user2.setPhoneNumber("9876543212");
        user2.setAddress("789 User Avenue");
        user2.setCity("Delhi");
        user2.setState("Delhi");
        user2.setPincode("110001");
        userService.createUser(user2);
    }
    
    private void createMovies() {
        // Movie 1
        Movie movie1 = new Movie();
        movie1.setTitle("Avengers: Endgame");
        movie1.setDescription("After the devastating events of Avengers: Infinity War, the universe is in ruins. With the help of remaining allies, the Avengers assemble once more to reverse Thanos' actions and restore balance to the universe.");
        movie1.setGenre("Action, Adventure, Drama");
        movie1.setLanguage("English");
        movie1.setDuration(181);
        movie1.setReleaseDate(LocalDate.of(2019, 4, 26));
        movie1.setDirector("Anthony Russo, Joe Russo");
        movie1.setCast(Arrays.asList("Robert Downey Jr.", "Chris Evans", "Mark Ruffalo", "Chris Hemsworth", "Scarlett Johansson"));
        movie1.setPosterUrl("https://via.placeholder.com/300x450/2c3e50/ecf0f1?text=Avengers%3A+Endgame");
        movie1.setTrailerUrl("https://www.youtube.com/watch?v=TcMBFSGVi1c");
        movie1.setRating("PG-13");
        movie1.setImdbRating(8.4);
        movie1.setUserRating(4.5);
        movie1.setTotalRatings(1000);
        movieService.createMovie(movie1);
        
        // Movie 2
        Movie movie2 = new Movie();
        movie2.setTitle("Spider-Man: No Way Home");
        movie2.setDescription("With Spider-Man's identity now revealed, Peter asks Doctor Strange for help. When a spell goes wrong, dangerous foes from other worlds start to appear, forcing Peter to discover what it truly means to be Spider-Man.");
        movie2.setGenre("Action, Adventure, Fantasy");
        movie2.setLanguage("English");
        movie2.setDuration(148);
        movie2.setReleaseDate(LocalDate.of(2021, 12, 17));
        movie2.setDirector("Jon Watts");
        movie2.setCast(Arrays.asList("Tom Holland", "Zendaya", "Benedict Cumberbatch", "Jacob Batalon", "Jon Favreau"));
        movie2.setPosterUrl("https://via.placeholder.com/300x450/8e44ad/ecf0f1?text=Spider-Man%3A+No+Way+Home");
        movie2.setTrailerUrl("https://www.youtube.com/watch?v=JfVOs4VSpmA");
        movie2.setRating("PG-13");
        movie2.setImdbRating(8.2);
        movie2.setUserRating(4.3);
        movie2.setTotalRatings(800);
        movieService.createMovie(movie2);
        
        // Movie 3
        Movie movie3 = new Movie();
        movie3.setTitle("Dune");
        movie3.setDescription("Paul Atreides, a brilliant and gifted young man born into a great destiny beyond his understanding, must travel to the most dangerous planet in the universe to ensure the future of his family and his people.");
        movie3.setGenre("Adventure, Drama, Sci-Fi");
        movie3.setLanguage("English");
        movie3.setDuration(155);
        movie3.setReleaseDate(LocalDate.of(2021, 10, 22));
        movie3.setDirector("Denis Villeneuve");
        movie3.setCast(Arrays.asList("Timothée Chalamet", "Rebecca Ferguson", "Oscar Isaac", "Josh Brolin", "Stellan Skarsgård"));
        movie3.setPosterUrl("https://via.placeholder.com/300x450/e74c3c/ecf0f1?text=Dune");
        movie3.setTrailerUrl("https://www.youtube.com/watch?v=n9xhJrPXop4");
        movie3.setRating("PG-13");
        movie3.setImdbRating(8.0);
        movie3.setUserRating(4.1);
        movie3.setTotalRatings(600);
        movieService.createMovie(movie3);
        
        // Movie 4
        Movie movie4 = new Movie();
        movie4.setTitle("Top Gun: Maverick");
        movie4.setDescription("After thirty years, Maverick is still pushing the envelope as a top naval aviator, but must confront ghosts of his past when he leads TOP GUN's elite graduates on a mission that demands the ultimate sacrifice from those chosen to fly it.");
        movie4.setGenre("Action, Drama");
        movie4.setLanguage("English");
        movie4.setDuration(131);
        movie4.setReleaseDate(LocalDate.of(2022, 5, 27));
        movie4.setDirector("Joseph Kosinski");
        movie4.setCast(Arrays.asList("Tom Cruise", "Miles Teller", "Jennifer Connelly", "Jon Hamm", "Glen Powell"));
        movie4.setPosterUrl("https://via.placeholder.com/300x450/27ae60/ecf0f1?text=Top+Gun%3A+Maverick");
        movie4.setTrailerUrl("https://www.youtube.com/watch?v=qSqVVswa420");
        movie4.setRating("PG-13");
        movie4.setImdbRating(8.3);
        movie4.setUserRating(4.6);
        movie4.setTotalRatings(700);
        movieService.createMovie(movie4);
    }
    
    private void createTheaters() {
        // Theater 1
        Theater theater1 = new Theater();
        theater1.setName("PVR Cinemas");
        theater1.setAddress("Phoenix MarketCity, Kurla");
        theater1.setCity("Mumbai");
        theater1.setState("Maharashtra");
        theater1.setPincode("400070");
        theater1.setPhoneNumber("+91-22-12345678");
        theater1.setEmail("pvr@example.com");
        theater1.setWebsite("https://www.pvrcinemas.com");
        theater1.setAmenities(Arrays.asList("AC", "Parking", "Food Court", "Wheelchair Access", "3D", "IMAX"));
        
        // Create screens for theater1
        Theater.Screen screen1 = new Theater.Screen();
        screen1.setName("Screen 1");
        screen1.setCapacity(200);
        screen1.setScreenType("IMAX");
        screen1.setFeatures(Arrays.asList("Dolby Atmos", "4K", "3D"));
        
        Theater.Screen screen2 = new Theater.Screen();
        screen2.setName("Screen 2");
        screen2.setCapacity(150);
        screen2.setScreenType("2D");
        screen2.setFeatures(Arrays.asList("Dolby Digital", "HD"));
        
        Theater.Screen screen3 = new Theater.Screen();
        screen3.setName("Screen 3");
        screen3.setCapacity(100);
        screen3.setScreenType("3D");
        screen3.setFeatures(Arrays.asList("Dolby Atmos", "4K"));
        
        theater1.setScreens(Arrays.asList(screen1, screen2, screen3));
        theaterService.createTheater(theater1);
        
        // Theater 2
        Theater theater2 = new Theater();
        theater2.setName("INOX Megaplex");
        theater2.setAddress("Inorbit Mall, Malad");
        theater2.setCity("Mumbai");
        theater2.setState("Maharashtra");
        theater2.setPincode("400064");
        theater2.setPhoneNumber("+91-22-87654321");
        theater2.setEmail("inox@example.com");
        theater2.setWebsite("https://www.inoxmovies.com");
        theater2.setAmenities(Arrays.asList("AC", "Parking", "Food Court", "Wheelchair Access", "3D", "4DX"));
        
        Theater.Screen screen4 = new Theater.Screen();
        screen4.setName("Screen 1");
        screen4.setCapacity(180);
        screen4.setScreenType("4DX");
        screen4.setFeatures(Arrays.asList("Dolby Atmos", "4K", "Motion Seats"));
        
        Theater.Screen screen5 = new Theater.Screen();
        screen5.setName("Screen 2");
        screen5.setCapacity(120);
        screen5.setScreenType("2D");
        screen5.setFeatures(Arrays.asList("Dolby Digital", "HD"));
        
        theater2.setScreens(Arrays.asList(screen4, screen5));
        theaterService.createTheater(theater2);
        
        // Theater 3
        Theater theater3 = new Theater();
        theater3.setName("Cinepolis");
        theater3.setAddress("Select City Walk, Saket");
        theater3.setCity("Delhi");
        theater3.setState("Delhi");
        theater3.setPincode("110017");
        theater3.setPhoneNumber("+91-11-11223344");
        theater3.setEmail("cinepolis@example.com");
        theater3.setWebsite("https://www.cinepolis.com");
        theater3.setAmenities(Arrays.asList("AC", "Parking", "Food Court", "Wheelchair Access", "3D", "VIP"));
        
        Theater.Screen screen6 = new Theater.Screen();
        screen6.setName("Screen 1");
        screen6.setCapacity(250);
        screen6.setScreenType("VIP");
        screen6.setFeatures(Arrays.asList("Dolby Atmos", "4K", "Recliner Seats"));
        
        Theater.Screen screen7 = new Theater.Screen();
        screen7.setName("Screen 2");
        screen7.setCapacity(200);
        screen7.setScreenType("3D");
        screen7.setFeatures(Arrays.asList("Dolby Digital", "4K"));
        
        theater3.setScreens(Arrays.asList(screen6, screen7));
        theaterService.createTheater(theater3);
    }
    
    private void createShows() {
        // Get movies and theaters
        List<Movie> movies = movieService.getAllMovies();
        List<Theater> theaters = theaterService.getAllTheaters();
        
        if (movies.isEmpty() || theaters.isEmpty()) {
            return;
        }
        
        Movie movie1 = movies.get(0); // Avengers: Endgame
        Movie movie2 = movies.get(1); // Spider-Man: No Way Home
        Movie movie3 = movies.get(2); // Dune
        Movie movie4 = movies.get(3); // Top Gun: Maverick
        
        Theater theater1 = theaters.get(0); // PVR Cinemas
        Theater theater2 = theaters.get(1); // INOX Megaplex
        Theater theater3 = theaters.get(2); // Cinepolis
        
        LocalDate today = LocalDate.now();
        
        // Create shows for the next 7 days
        for (int day = 0; day < 7; day++) {
            LocalDate showDate = today.plusDays(day);
            
            // Show 1: Avengers: Endgame at PVR Screen 1 (IMAX)
            Show show1 = new Show();
            show1.setMovieId(movie1.getId());
            show1.setTheaterId(theater1.getId());
            show1.setScreenName("Screen 1");
            show1.setShowDate(showDate);
            show1.setShowTime(LocalTime.of(10, 0));
            show1.setEndTime(LocalTime.of(13, 1));
            show1.setPrice(500.0);
            show1.setShowType("IMAX");
            show1.setLanguage("English");
            show1.setSeats(createSeats(200, 500.0));
            showService.createShow(show1);
            
            // Show 2: Spider-Man: No Way Home at PVR Screen 2
            Show show2 = new Show();
            show2.setMovieId(movie2.getId());
            show2.setTheaterId(theater1.getId());
            show2.setScreenName("Screen 2");
            show2.setShowDate(showDate);
            show2.setShowTime(LocalTime.of(14, 0));
            show2.setEndTime(LocalTime.of(16, 28));
            show2.setPrice(350.0);
            show2.setShowType("2D");
            show2.setLanguage("English");
            show2.setSeats(createSeats(150, 350.0));
            showService.createShow(show2);
            
            // Show 3: Dune at INOX Screen 1 (4DX)
            Show show3 = new Show();
            show3.setMovieId(movie3.getId());
            show3.setTheaterId(theater2.getId());
            show3.setScreenName("Screen 1");
            show3.setShowDate(showDate);
            show3.setShowTime(LocalTime.of(18, 0));
            show3.setEndTime(LocalTime.of(20, 35));
            show3.setPrice(600.0);
            show3.setShowType("4DX");
            show3.setLanguage("English");
            show3.setSeats(createSeats(180, 600.0));
            showService.createShow(show3);
            
            // Show 4: Top Gun: Maverick at Cinepolis Screen 1 (VIP)
            Show show4 = new Show();
            show4.setMovieId(movie4.getId());
            show4.setTheaterId(theater3.getId());
            show4.setScreenName("Screen 1");
            show4.setShowDate(showDate);
            show4.setShowTime(LocalTime.of(21, 0));
            show4.setEndTime(LocalTime.of(23, 11));
            show4.setPrice(800.0);
            show4.setShowType("VIP");
            show4.setLanguage("English");
            show4.setSeats(createSeats(250, 800.0));
            showService.createShow(show4);
        }
    }
    
    private List<Show.Seat> createSeats(int capacity, double basePrice) {
        List<Show.Seat> seats = new java.util.ArrayList<>();
        
        for (int i = 1; i <= capacity; i++) {
            Show.Seat seat = new Show.Seat();
            seat.setSeatNumber("A" + i);
            seat.setSeatType("Standard");
            seat.setPrice(basePrice);
            seat.setBooked(false);
            seats.add(seat);
        }
        
        return seats;
    }
}
