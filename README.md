# BookMyShow - Movie Booking Application

A full-stack web application for movie ticket booking built with Spring Boot (Backend) and React (Frontend).

## 🎬 Features

### Backend (Spring Boot)
- **RESTful API** for movie, theater, show, and booking management
- **MongoDB** database integration
- **Spring Security** for authentication
- **CORS** enabled for frontend integration
- **Data initialization** with sample movies and theaters
- **Comprehensive CRUD operations** for all entities

### Frontend (React)
- **Modern React** with TypeScript
- **Responsive design** with Bootstrap
- **Movie browsing** with image display
- **Theater listings** and show times
- **Booking system** with seat selection
- **Search functionality** for movies and theaters
- **User authentication** (login/signup)
- **Profile management**

## 🚀 Tech Stack

### Backend
- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data MongoDB**
- **Spring Security**
- **Maven** for dependency management
- **MongoDB** database

### Frontend
- **React 19.1.1**
- **TypeScript**
- **React Bootstrap 2.10.10**
- **React Router DOM 7.8.2**
- **Axios** for API calls
- **CSS3** for styling

## 📁 Project Structure

```
BookMyShow/
├── frontend/                 # React frontend application
│   ├── public/              # Static files
│   ├── src/
│   │   ├── components/      # Reusable React components
│   │   ├── contexts/        # React contexts (Auth)
│   │   ├── pages/           # Page components
│   │   ├── services/        # API service layer
│   │   └── App.tsx          # Main App component
│   ├── package.json
│   └── tsconfig.json
├── src/main/java/com/example/bookmyshow/
│   ├── config/              # Configuration classes
│   ├── controller/          # REST controllers
│   ├── model/               # Entity models
│   ├── repository/          # Data repositories
│   ├── service/             # Business logic services
│   └── BookMyShowApplication.java
├── src/main/resources/
│   ├── application.properties
│   ├── static/              # Static web resources
│   └── templates/           # Thymeleaf templates
├── pom.xml                  # Maven configuration
└── README.md
```

## 🛠️ Installation & Setup

### Prerequisites
- **Java 17** or higher
- **Node.js 16** or higher
- **MongoDB** (local or cloud)
- **Maven 3.6+**
- **Git**

### Backend Setup

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd BookMyShow
   ```

2. **Configure MongoDB**
   - Install MongoDB locally or use MongoDB Atlas
   - Update `src/main/resources/application.properties` if needed:
   ```properties
   spring.data.mongodb.uri=mongodb://localhost:27017/bookmyshow
   ```

3. **Run the backend**
   ```bash
   mvn spring-boot:run
   ```
   The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Navigate to frontend directory**
   ```bash
   cd frontend
   ```

2. **Install dependencies**
   ```bash
   npm install
   ```

3. **Start the development server**
   ```bash
   npm start
   ```
   The frontend will start on `http://localhost:4000`

## 🎯 API Endpoints

### Movies
- `GET /api/movies` - Get all active movies
- `GET /api/movies/{id}` - Get movie by ID
- `GET /api/movies/search?query={term}` - Search movies
- `GET /api/movies/genre/{genre}` - Get movies by genre
- `GET /api/movies/language/{language}` - Get movies by language

### Theaters
- `GET /api/theaters` - Get all active theaters
- `GET /api/theaters/{id}` - Get theater by ID
- `GET /api/theaters/search?query={term}` - Search theaters
- `GET /api/theaters/city/{city}` - Get theaters by city

### Shows
- `GET /api/shows` - Get all active shows
- `GET /api/shows/movie/{movieId}` - Get shows by movie
- `GET /api/shows/theater/{theaterId}` - Get shows by theater
- `GET /api/shows/date/{date}` - Get shows by date

### Bookings
- `GET /api/bookings` - Get all bookings
- `POST /api/bookings` - Create new booking
- `GET /api/bookings/user/{userId}` - Get user bookings

## 🎨 Features Overview

### Movie Management
- Browse movies with poster images
- Filter by genre, language, rating
- Search functionality
- Movie details with cast, director, ratings

### Theater Management
- View theaters by city/state
- Theater amenities and contact info
- Screen information

### Show Management
- Show times and dates
- Seat availability
- Pricing information
- Language and show type

### Booking System
- Seat selection
- Booking confirmation
- User booking history
- Payment integration ready

## 🔧 Configuration

### Database Configuration
The application uses MongoDB. Update the connection string in `application.properties`:

```properties
spring.data.mongodb.uri=mongodb://localhost:27017/bookmyshow
```

### CORS Configuration
CORS is configured to allow requests from `http://localhost:4000` (React dev server).

### Security Configuration
Basic authentication is implemented with in-memory user details.

## 📱 Screenshots

The application includes:
- **Home Page** with featured movies
- **Movies Page** with grid layout and filters
- **Movie Details** with comprehensive information
- **Theaters Page** with location-based listings
- **Booking Page** with seat selection
- **User Profile** and booking history

## 🚀 Deployment

### Backend Deployment
1. Build the JAR file:
   ```bash
   mvn clean package
   ```

2. Run the JAR:
   ```bash
   java -jar target/BookMyShow-0.0.1-SNAPSHOT.jar
   ```

### Frontend Deployment
1. Build the React app:
   ```bash
   cd frontend
   npm run build
   ```

2. Deploy the `build` folder to your web server

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

Created with ❤️ for learning and demonstration purposes.

## 🔗 Links

- **Backend API**: http://localhost:8080
- **Frontend App**: http://localhost:4000
- **API Documentation**: Available at `/api` endpoints

## 📞 Support

If you have any questions or need help, please open an issue in the repository.

---

**Happy Coding! 🎬🎭**