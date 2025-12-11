@echo off
echo ====================================
echo Library Microservices - Startup Script
echo ====================================
echo.

echo Step 1: Building all modules...
call mvn clean install -DskipTests
if %ERRORLEVEL% NEQ 0 (
    echo Build failed!
    pause
    exit /b 1
)

echo.
echo Step 2: Starting Discovery Service (Eureka)...
start "Discovery Service" cmd /k "cd discovery-service && mvn spring-boot:run"
echo Waiting 30 seconds for Eureka to start...
timeout /t 30 /nobreak

echo.
echo Step 3: Starting Auth Service...
start "Auth Service" cmd /k "cd auth-service && mvn spring-boot:run"
timeout /t 10 /nobreak

echo.
echo Step 4: Starting Book Service...
start "Book Service" cmd /k "cd book-service && mvn spring-boot:run"
timeout /t 10 /nobreak

echo.
echo Step 5: Starting Member Service...
start "Member Service" cmd /k "cd member-service && mvn spring-boot:run"
timeout /t 10 /nobreak

echo.
echo Step 6: Starting Loan Service...
start "Loan Service" cmd /k "cd loan-service && mvn spring-boot:run"
timeout /t 10 /nobreak

echo.
echo Step 7: Starting API Gateway...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo.
echo ====================================
echo All services are starting!
echo ====================================
echo.
echo Service URLs:
echo - Eureka Dashboard: http://localhost:8761
echo - API Gateway: http://localhost:8080
echo - Auth Service: http://localhost:8081
echo - Book Service: http://localhost:8082
echo - Member Service: http://localhost:8083
echo - Loan Service: http://localhost:8084
echo.
echo Default credentials:
echo - Admin: admin / admin123
echo - Librarian: librarian / librarian123
echo.
pause

