# Assignment – Fresher (Option B - Full DB lessons)

## What this project contains
- DSA: Balanced parentheses checker
  - Class: com.example.assignment.dsa.BalancedParentheses
  - Method: isBalanced(String s) : boolean
- Backend APIs (Spring Boot):
  - POST /courses/{courseId}/enroll?userId={userId}  -> enroll a user (for testing)
  - GET  /courses/{courseId}/lessons?userId={userId} -> returns lessons if user is enrolled; otherwise 403 Forbidden
- H2 in-memory DB used for lessons and enrollments
- Preloaded demo lessons for courses 10 and 20 (preload runs at startup)

## Requirements
- Java 17 JDK
- Maven

## Run
1. Unzip the project
2. In project root (where pom.xml is), run:
   mvn spring-boot:run
3. App runs at http://localhost:8080
4. H2 console: http://localhost:8080/h2-console
   - JDBC URL: jdbc:h2:mem:assign
   - Username: sa
   - Password: (blank)

## Testing with Postman / curl
1. Try accessing lessons without enrolling (should get 403):
   GET http://localhost:8080/courses/10/lessons?userId=1
2. Enroll user 1 to course 10:
   POST http://localhost:8080/courses/10/enroll?userId=1
3. Now GET lessons again:
   GET http://localhost:8080/courses/10/lessons?userId=1
   Response is JSON array of lessons.

## DSA usage (example):
BalancedParentheses.isBalanced("(()())") -> true
BalancedParentheses.isBalanced("") -> true
