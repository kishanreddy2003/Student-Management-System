# 🎓 Student Management System

Spring Boot REST API to manage students, courses, enrollments, authentication and managing profile.

The development of this project was part of the Backend Developer Assessment.

---

# 📌 Functional Requirements

## 👨‍💼 Admin Operations

### 1. Student Admission

Admin can add students to the teacher group using:

- Name
- Date of Birth
- Gender
- Unique Student Code

### Address Management

Students can have multiple addresses:

- Permanent Address
- Current Address

### Relationship

```text
Student → OneToMany → Address
```

---

## 📚 Course Management

Admin has the ability to create courses using:

- Course Name
- Description
- Course Type
- Duration
- Topics

---

## 📝 Course Assignment

Admin can add courses to students.

### Relationship

```text
Student ↔ ManyToMany ↔ Course
```

Implemented using:

```java
@ManyToMany
@JoinTable(
    name = "student_courses",
    joinColumns = @JoinColumn(name = "student_id"),
    inverseJoinColumns = @JoinColumn(name = "course_id")
)
private Set<Course> courses;
```

---

## 🔍 Search Functionalities

- Pick someone's name to get them.Call students by name.
- Get students assigned to a particular course

---

# 👨‍🎓 Student Operations

## Profile Management

Students can update:

- Email
- Mobile Number
- Parents' Names
- Address

---

## Course Search & Enrollment

Students can:

- Search assigned courses/topics
- Leave a course

---

# 🛠️ Technical Requirements

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
Spring Boot | REST API Development |
Spring Security for Authentication & Authorization.
Spring Data JPA is the database access layer of Spring.Spring Data JPA is the database access layer of Spring.
| Hibernate | ORM Framework |
| MySQL | Database |
| JWT | Token-Based Authentication |
| Swagger/OpenAPI | API Documentation |
| Lombok | Boilerplate Reduction |
| Maven | Build Tool |

---

# 🏗️ Architecture

```text
Client
   ↓
Controller Layer
   ↓
Service Layer
   ↓
Repository Layer
   ↓
MySQL Database
```

---

# 🔐 Authentication

For this project, we are using Spring Security and JWT Authentication.

## Admin Login

Admin can logon with login credentials.

### API

```http
POST /api/auth/admin/login
```

### Request

```json
{
  "username": "admin",
  "password": "admin123"
}
```

---

## Student Validation

Students authenticate using:

- studentCode
- dateOfBirth

### API

```http
POST /api/auth/student/login
```

### Request

```json
{
  "studentCode": "STU101",
  "dateOfBirth": "2002-06-20"
}
```

---

# 🗄️ Database Tables

```text
students
addresses
courses
student_courses
users
```

---

# 📌 API Endpoints

# Admin APIs

| Method | Endpoint | Description |
|---|---|---|
This endpoint is used to add a student.This endpoint will be used for adding a student.
This is a root course-level resource that can be used to add courses.This is a root course level resource to add courses.
This endpoint can be used to assign a course to a student.This endpoint will be used for assigning Course to a student.
Search for a student named with a value.
Get students for a course getting via API.

---

# Student APIs

| Method | Endpoint | Description |
|---|---|---|
Update the student profile.PUT /api/v1/student/update/{studentId} Update Profile
Retrieves the list of courses that a student is assigned to.GET /api/student/{studentId}/courses: Get Assigned Courses: Returns the list of courses assigned to a student.
Removes a student from a course. 


---

# 📖 Swagger Documentation

Swagger UI:

```text
http://localhost:8082/swagger-ui/index.html
```

---

# ⚙️ Project Setup

# Clone Repository

```bash
git clone https://github.com/kishanreddy2003/Student-Management-System.git
```

---

# Configure Database

Update `application.yml`

```yaml
spring:
  application:
    name: student-management-system

  datasource:
    url: jdbc:mysql://localhost:3306/smsdb
    username: root
    password: test

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true

server:
  port: 8082
```

---

# Build Project

```bash
mvn clean install
```

---

# Run Application

```bash
mvn spring-boot:run
```

---

# ✅ Validation

The Jakarta Validation is used.

Example:

```java

	 @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be a past date")
    private LocalDate dateOfBirth;
	
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;
```

---

# ⚠️ Exception Handling

Implements global exception handling with:

```java
@ControllerAdvice
```

Custom Exceptions:

- ResourceNotFoundException
- BusinessException

---

# 🧪 Unit Testing

Unit testing is done using JUnit and Mockito.

Run tests:

```bash
mvn test
```

---

# 🌟 Features Implemented

- Layered Architecture
- DTO Pattern
- JWT Authentication
- Role-Based Access Control
- Swagger Documentation
- Global Exception Handling
- Validation
- Clean Code Structure
- Many-to-Many Mapping
- One-to-Many Mapping

---

# 👨‍💻 Author

Kishan Reddy

Java Backend Developer
