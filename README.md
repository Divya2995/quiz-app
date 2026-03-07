# Notes Application

A full-stack Notes Application built with Spring Boot (backend) and HTML/CSS/JavaScript (frontend) with MySQL database.

## Features

- User Registration & Login
- Create, Read, Update, Delete Notes
- Responsive UI with gradient design
- MySQL database integration
- RESTful API

## Technologies Used

### Backend
- Java 17+
- Spring Boot 4.0.3
- Spring Data JPA
- MySQL 8.0+
- Maven

### Frontend
- HTML5
- CSS3
- Vanilla JavaScript
- Fetch API

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Modern web browser

## Setup Instructions

### 1. Database Setup

```sql
CREATE DATABASE notesdb;
```

### 2. Configure Database

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the Application

```bash
cd backend
./mvnw spring-boot:run
```

### 4. Access the Application

- Register: http://localhost:8080/register.html
- Login: http://localhost:8080/login.html
- Notes App: http://localhost:8080/index.html

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | /users/register | Register new user |
| POST | /users/login | User login |
| POST | /users/logout | User logout |
| GET | /notes | Get all notes |
| POST | /notes | Create a note |
| PUT | /notes/{id} | Update a note |
| DELETE | /notes/{id} | Delete a note |

## Project Structure

```
notes-app/
├── backend/
│   ├── src/main/java/com/notesapp/
│   │   ├── NotesappApplication.java
│   │   ├── controller/
│   │   │   ├── NoteController.java
│   │   │   └── UserController.java
│   │   ├── entity/
│   │   │   ├── Note.java
│   │   │   └── User.java
│   │   └── repository/
│   │       ├── NoteRepository.java
│   │       └── UserRepository.java
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── static/
│   │       ├── index.html
│   │       ├── login.html
│   │       └── register.html
│   └── pom.xml
└── README.md
```

## Screenshots

### Login Page
Beautiful gradient purple design with form validation.

### Register Page
User registration with password confirmation.

### Notes Dashboard
Responsive grid layout for managing notes.

## License

This project is open source and available for educational purposes.

## Author

Built with ❤️ using Spring Boot and MySQL
