🎓 Course Enrollment Management System

A RESTful backend application developed using Java, Spring Boot, Spring Data JPA and MySQL to manage courses and student enrollments.
The application provides APIs to create and retrieve courses, enroll students in courses, and view student enrollment details.


🚀 Technologies Used

Java – Programming Language

Spring Boot – Backend Framework

Spring Data JPA – Database Operations

Hibernate – ORM Framework

MySQL – Relational Database

Maven – Dependency Management

Swagger / OpenAPI – API Documentation

Bean Validation – Request Validation

Git & GitHub – Version Control


✨ Features

1. Course Management

Create new courses.

Retrieve all available courses.

Support pagination while fetching courses.

Search courses by title.

Retrieve course details using course ID.

Validate course details before saving.


2. Student Enrollment

Enroll students in available courses.

Retrieve all courses enrolled by a particular student.

Prevent duplicate course enrollments.

Validate student and course existence.


3. Exception Handling

Global exception handling using @RestControllerAdvice.

Custom exceptions for handling application errors.

Meaningful HTTP status codes and error messages.


4. Request Validation

Title must not be blank.

Course price cannot be negative.

Validate incoming request data using Bean Validation.


Course Search and Pagination

The course listing API supports:

Pagination

Optional search by course title


📖 API Documentation

This project uses Swagger UI for API documentation and testing.

After starting the application, open:

http://localhost:8080/swagger-ui/index.html

Swagger provides an interactive interface to explore and test the REST APIs.


👨‍💻 Developer
Tejas Kumbhare
Java Backend Developer | Fresher
