# BookMyShow Clone

React frontend + Spring Boot backend with MongoDB.

This repository now serves a React SPA for the user interface and exposes REST APIs from the Spring Boot backend. The minimal slice includes session-based signup/login, city selection, and movies listing.

## What’s included in this slice

Backend
- Session-based authentication endpoints (no JWT):
  - POST /api/auth/register
  - POST /api/auth/login
  - POST /api/auth/logout
  - GET  /api/auth/me
- CORS enabled for http://localhost:5173 (React dev server), cookies allowed.
- Cities endpoint: GET /api/cities (seeded in-memory list).
- Movies endpoint: GET /api/movies (existing service; city filter can be added later).

Frontend
- React (Vite + TypeScript + Material UI) placed in `frontend/`.
- Pages: Register, Login, City Select, Movies List.
- Session cookies are used by the browser; fetch is configured with credentials where needed.

## Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 18+ and pnpm or npm (examples below use npm)
- MongoDB running locally (or configure a connection string)

## Backend: run locally

1) Install dependencies and start Spring Boot:
```bash
./mvnw spring-boot:run
```
The backend runs on http://localhost:8080.

2) Ensure MongoDB is available:
- Default configuration expects local MongoDB; adjust `src/main/resources/application.properties` if needed.

## Frontend: run locally

1) Install dependencies:
```bash
cd frontend
npm install
```

2) Start the dev server:
```bash
npm run dev
```
The app runs on http://localhost:5173. API calls to `/api/**` are proxied to http://localhost:8080.

## Usage

1) Open http://localhost:5173.
2) Register a user on the Register page.
3) Login with your email and password.
4) Select a city.
5) View the Movies list.

## Notes

- This is the first step toward the full experience (BookMyShow-level).
- Thymeleaf templates remain in the repo but are no longer used by the UI.
- Authentication is session-based. The React app sends requests with credentials included and relies on the JSESSIONID cookie.

## Next milestones (planned)

- Shows listing filtered by movie and city.
- Seat map and in-memory seat hold with TTL.
- Mock payment and booking confirmation.
- My Bookings page.
- Admin tools for seeding movies, theaters, and shows.
- Optional: Switch in-memory seat holds to Redis.

## Scripts

- Backend: `./mvnw spring-boot:run`
- Frontend:
  - `npm run dev` – dev server
  - `npm run build` – production build
  - `npm run preview` – preview build