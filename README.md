# LuckyDraw 2
A web-based on mini game built with Spring Boot + JavaScript + MySQL, featuring user login, character progression, draw mechanics and puzzle-solving.
>**Status: Work in progress(actively developed)**

## Tech Stack
- Backend: Spring Boot 4.2.0, Spring Security, JWT, MyBatis, MySQL
- Frontend: HTML, CSS, JavaScript
- Build: Maven /Java 21

 ## Current Progress
 - [x] Project skeleton and Maven configuration, including basic logging and business exception
 - [x] User login and registration with Spring Security + JWT
 - [x] Resource and character purchase
 - [x] Basic character and user-character management
 - [x] Initial static page, involving login, draw, character and so on
 - [x] Draw mechanism and resource update
 - [ ] Character develop and equipment
 - [ ] Mail modules
 - [ ] Character progression system
 - [ ] Core gameplay/level modules
 - [ ] Complete frontend-backend integration and UI polish

## How to Run
1. Requirements: JDK 21+, MySQL, Maven
2. Create the database and update datasource settings in src/main/resources/application.properties
3.  Run the backend:
   ```bash
   cd luckydraw2
   ./mvnw spring-boot:run
   ```
