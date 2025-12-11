#!/bin/bash

echo "===================================="
echo "Library Microservices - Startup Script"
echo "===================================="
echo ""

echo "Step 1: Building all modules..."
mvn clean install -DskipTests
if [ $? -ne 0 ]; then
    echo "Build failed!"
    exit 1
fi

echo ""
echo "Step 2: Starting Discovery Service (Eureka)..."
cd discovery-service
mvn spring-boot:run &
cd ..
echo "Waiting 30 seconds for Eureka to start..."
sleep 30

echo ""
echo "Step 3: Starting Auth Service..."
cd auth-service
mvn spring-boot:run &
cd ..
sleep 10

echo ""
echo "Step 4: Starting Book Service..."
cd book-service
mvn spring-boot:run &
cd ..
sleep 10

echo ""
echo "Step 5: Starting Member Service..."
cd member-service
mvn spring-boot:run &
cd ..
sleep 10

echo ""
echo "Step 6: Starting Loan Service..."
cd loan-service
mvn spring-boot:run &
cd ..
sleep 10

echo ""
echo "Step 7: Starting API Gateway..."
cd api-gateway
mvn spring-boot:run &
cd ..

echo ""
echo "===================================="
echo "All services are starting!"
echo "===================================="
echo ""
echo "Service URLs:"
echo "- Eureka Dashboard: http://localhost:8761"
echo "- API Gateway: http://localhost:8080"
echo "- Auth Service: http://localhost:8081"
echo "- Book Service: http://localhost:8082"
echo "- Member Service: http://localhost:8083"
echo "- Loan Service: http://localhost:8084"
echo ""
echo "Default credentials:"
echo "- Admin: admin / admin123"
echo "- Librarian: librarian / librarian123"
echo ""

