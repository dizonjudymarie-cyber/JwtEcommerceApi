Laboratory 10: JWT Authentication in Spring Boot (Ecommerce API)

Name: Dizon Judy Marie  A.
      Colele, Shella
Project: JWT Secured Ecommerce API  
Framework: Spring Boot + Spring Security + MySQL  

Objective
This project demonstrates how to implement JWT (JSON Web Token) Authentication in a Spring Boot REST API.  
It removes session-based authentication and replaces it with a stateless token-based security system.

 Features
- User Login with JWT Token generation
- Spring Security Authentication Filter
- Stateless session management
- MySQL database integration
- Protected API endpoints
- BCrypt password encryption
- Token validation per request

 Tech Stack
- Java 21
- Spring Boot
- Spring Security
- MySQL
- JJWT (JSON Web Token)
- Maven

Database Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

 JWT Configuration

```properties
jwt.secret=ws101ws101ws101ws101ws101ws101
jwt.expiration=86400000


📌 Take screenshot of:

* ✔ “HikariPool-1 - Start completed”
* ✔ No database connection errors
* ✔ Spring Boot running successfully

 📌 Authentication Flow

1. User sends login request
2. Server validates credentials
3. Server generates JWT token
4. Client stores token
5. Token is sent in every request
6. Server validates token before granting access

🔑 Login API (REQUIRED TEST)

 Endpoint:
POST http://localhost:8080/api/auth/login
```

 Request Body:
json
{
  "username": "admin",
  "password": "12345"
}
```

### Response:

```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6..."
}
```

---

 📚 References / Sources

* [https://jwt.io/introduction/](https://jwt.io/introduction/)
* [https://docs.spring.io/spring-security/reference/](https://docs.spring.io/spring-security/reference/)
* [https://github.com/jwtk/jjwt](https://github.com/jwtk/jjwt)
* [https://spring.io/projects/spring-boot](https://spring.io/projects/spring-boot)
* [https://www.baeldung.com/spring-security-jwt](https://www.baeldung.com/spring-security-jwt)
