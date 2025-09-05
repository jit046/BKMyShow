Write-Host "Starting BookMyShow Application..." -ForegroundColor Green
Write-Host ""

# Start Backend in a new PowerShell window
Write-Host "Starting Backend (Spring Boot)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PWD'; mvn spring-boot:run"

# Wait for backend to start
Write-Host "Waiting 15 seconds for backend to start..." -ForegroundColor Cyan
Start-Sleep -Seconds 15

# Start Frontend in a new PowerShell window
Write-Host "Starting Frontend (React)..." -ForegroundColor Yellow
Start-Process powershell -ArgumentList "-NoExit", "-Command", "cd '$PWD\frontend'; npm start"

Write-Host ""
Write-Host "Both applications are starting in separate windows..." -ForegroundColor Green
Write-Host "Backend will be available at: http://localhost:8080" -ForegroundColor Cyan
Write-Host "Frontend will be available at: http://localhost:4000" -ForegroundColor Cyan
Write-Host ""
Write-Host "Press any key to exit this window..." -ForegroundColor White
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
