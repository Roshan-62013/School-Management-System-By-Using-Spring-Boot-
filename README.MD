# 📚 School Management System

A Spring Boot-based School Management System that manages students, teachers, courses, and enrollments using PostgreSQL database.

---

## 🚀 Tech Stack

- Backend: Spring Boot, Spring MVC, Spring Data JPA
- Database: PostgreSQL
- Build Tool: Maven
- ORM: Hibernate
- API Testing: Postman

---

## 📌 Features

- Student Management (Add, Update, Delete, View)
- Teacher Management
- Course Management
- Student Enrollment in Courses
- RESTful APIs
- Validation & Exception Handling

---

## 📂 Project Structure

com.school.management
│── controller  
│── service  
│── repository  
│── entity  
│── dto  
│── exception  
│── config  

---

## 🗄️ Database Configuration (PostgreSQL)

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/school_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 📊 ER Diagram

### Entities

1. Student
   - student_id (PK)
   - name
   - email
   - age

2. Teacher
   - teacher_id (PK)
   - name
   - subject

3. Course
   - course_id (PK)
   - course_name
   - duration

4. Enrollment
   - enrollment_id (PK)
   - student_id (FK)
   - course_id (FK)

### Relationships

- One Student can enroll in multiple Courses
- One Course can have multiple Students
- One Teacher can teach multiple Courses

---

## 🔌 API Endpoints

### Student APIs
- POST /students → Add student
- GET /students → Get all students
- GET /students/{id} → Get student by ID
- PUT /students/{id} → Update student
- DELETE /students/{id} → Delete student

### Course APIs
- POST /courses
- GET /courses

### Enrollment APIs
- POST /enrollments → Enroll student in course
- GET /enrollments

---

## ⚙️ How to Run

1. Clone the repository
```
git clone https://github.com/your-username/school-management.git
```

2. Navigate to project folder
```
cd school-management
```

3. Run the application
```
mvn spring-boot:run
```

4. Access APIs
```
http://localhost:8080
```

---

## 📌 Future Enhancements

- Add Spring Security (JWT Authentication)
- Build Frontend using React
- Add Dashboard & Reports
- Email Notification System

---

## 💡 Resume Description

Developed a School Management System using Spring Boot and PostgreSQL with REST APIs for managing students, teachers, and course enrollments. Implemented CRUD operations, relational mapping, and layered architecture.