# Notes Application - Spring Boot + MySQL

A full-stack Notes Application built with Spring Boot backend and HTML/CSS/JavaScript frontend.

## Project Structure

```
notesapp
├── src/main/java/com/notesapp
│   ├── NotesappApplication.java          # Main Spring Boot application
│   ├── controller/NoteController.java    # REST API endpoints
│   ├── entity/Note.java                  # Note entity model
│   └── repository/NoteRepository.java    # JPA repository
├── src/main/resources
│   ├── application.properties            # Database configuration
│   └── static/index.html                 # Frontend UI
└── pom.xml                               # Maven dependencies
```

## Features

- Create new notes with title and description
- View all notes in a responsive grid layout
- Delete notes
- RESTful API with CRUD operations
- MySQL database integration
- CORS enabled for frontend access

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Any modern web browser

## Database Setup

1. Install and start MySQL server

2. Create the database:
```sql
CREATE DATABASE notesdb;
```

3. Update credentials in `src/main/resources/application.properties` if needed:
```properties
spring.datasource.username=root
spring.datasource.password=root
```

## Running the Application

1. Navigate to the backend directory:
```bash
cd backend
```

2. Build the project:
```bash
./mvnw clean install
```

3. Run the application:
```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## Accessing the Application

Open your browser and navigate to:
```
http://localhost:8080/index.html
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /notes | Get all notes |
| POST | /notes | Create a new note |
| PUT | /notes/{id} | Update a note |
| DELETE | /notes/{id} | Delete a note |

## API Usage Examples

### Create a Note
```bash
curl -X POST http://localhost:8080/notes \
  -H "Content-Type: application/json" \
  -d '{"title":"My Note","description":"This is a test note"}'
```

### Get All Notes
```bash
curl http://localhost:8080/notes
```

### Delete a Note
```bash
curl -X DELETE http://localhost:8080/notes/1
```

## Technologies Used

### Backend
- Spring Boot 4.0.3
- Spring Data JPA
- MySQL Connector
- Maven

### Frontend
- HTML5
- CSS3 (with gradients and animations)
- Vanilla JavaScript (Fetch API)

## Configuration

The application uses the following default configuration:

- Server Port: 8080
- Database: MySQL
- Database Name: notesdb
- Hibernate DDL: update (auto-creates tables)
- SQL Logging: enabled

## Troubleshooting

### Database Connection Issues
- Ensure MySQL is running
- Verify database credentials in `application.properties`
- Check if `notesdb` database exists

### Port Already in Use
If port 8080 is already in use, change it in `application.properties`:
```properties
server.port=8081
```

### CORS Issues
The application is configured with `@CrossOrigin(origins = "*")` to allow all origins. For production, restrict this to specific domains.

## Development Notes

- The application uses `spring.jpa.hibernate.ddl-auto=update` which automatically creates/updates database tables
- SQL queries are logged to console for debugging
- The frontend is served from the `static` folder and accessible at the root URL

## License

This project is open source and available for educational purposes.
