# EV Charging Station Management System

Microservices project built with Java, Spring Boot, Eureka and API Gateway.

## Services
- Eureka-server: service discovery
- Gateway-server: API gateway
- User-service, Vehicle-service, Station-service
- Slot-booking-service, Charging-session-service
- billing-service, Feedback-service

## Tech Stack
Java, Spring Boot, Spring Cloud, MySQL, Maven

## How to Run
1. Create MySQL databases and set your username and password in each service's application.properties
2. Start Eureka-server first, then other services, then Gateway-server
