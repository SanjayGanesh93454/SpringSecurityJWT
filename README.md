# Spring Security JWT Authentication

## Project Overview
This project implements a secure REST API using Spring Boot, Spring Security, and JSON Web Tokens (JWT). It provides user authentication and role-based authorization to protect API endpoints.

## Technologies Used
- Java 25
- Spring Boot 4.2.1
- Spring Security
- JWT (JSON Web Token)
- Maven
- REST API
- Jakarta Validation

## Features
- JWT-based authentication
- Secure password encryption using BCrypt
- Role-based access control
- USER and ADMIN roles
- Stateless session management
- Protected REST API endpoints
- Login input validation
- JWT token expiration

## Project Structure

src/main/java/com/example/springsecurityjwt/
- config
  - SecurityConfig.java
  - UserConfig.java
- controller
  - AuthController.java
  - UserController.java
- dto
  - LoginRequest.java
  - AuthResponse.java
- model
  - Role.java
- security
  - JwtService.java
  - JwtAuthenticationFilter.java

## API Endpoints

| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/login | Public |
| GET | /api/user/dashboard | USER, ADMIN |
| GET | /api/admin/dashboard | ADMIN |

## Demo Credentials

### USER
- Username: sanjay
- Password: user123

### ADMIN
- Username: admin
- Password: admin123

Note: These credentials are for local demonstration only.

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure Java 25.
4. Reload Maven dependencies.
5. Run SpringSecurityJwtApplication.java.
6. Application runs at:

http://localhost:8080

## JWT Authentication Flow

1. User sends login credentials.
2. Spring Security validates the credentials.
3. JWT token is generated after successful authentication.
4. Client sends the token in the Authorization header.
5. JWT filter validates the token.
6. User role is checked before granting access.
7. Unauthorized access is rejected.

## Design Choices

- JWT is used for token-based authentication.
- Stateless session management avoids server-side sessions.
- BCrypt is used for password hashing.
- Role-based authorization separates USER and ADMIN permissions.
- OncePerRequestFilter validates JWT tokens.
- Jakarta Validation checks login inputs.
- JWT expiration is configured to one hour.

## Testing

API testing can be performed using Postman.

- Test USER login.
- Test ADMIN login.
- Verify USER dashboard access.
- Verify ADMIN dashboard access.
- Verify USER cannot access ADMIN endpoints.
- Test invalid login credentials.
- Test empty username and password validation.

## Future Enhancements

- Database integration.
- Refresh token support.
- User registration.
- Automated security testing.

## Author

Sanjay Ganesh S.

B.E. Computer Science and Engineering