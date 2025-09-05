@echo off
echo Starting BookMyShow Application...
echo.

echo Starting Backend (Spring Boot)...
start "Backend" cmd /k "cd /d %~dp0 && mvn spring-boot:run"

echo Waiting 10 seconds for backend to start...
timeout /t 10 /nobreak > nul

echo Starting Frontend (React)...
start "Frontend" cmd /k "cd /d %~dp0\frontend && npm start"

echo.
echo Both applications are starting...
echo Backend will be available at: http://localhost:8080
echo Frontend will be available at: http://localhost:4000
echo.
echo Press any key to exit this window...
pause > nul
