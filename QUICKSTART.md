# Quick Start Guide - Notes Application

## Setup in 3 Steps

### Step 1: Setup MySQL Database
```sql
-- Login to MySQL
mysql -u root -p

-- Create database
CREATE DATABASE notesdb;

-- Exit MySQL
exit;
```

### Step 2: Configure Application
Edit `backend/src/main/resources/application.properties` and update your MySQL credentials:
```properties
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

### Step 3: Run the Application
```bash
cd backend
./mvnw spring-boot:run
```

### Step 4: Access the Application
Open your browser and go to:
```
http://localhost:8080/index.html
```

## What You'll See

- A beautiful gradient purple interface
- Input fields for Title and Description
- An "Add Note" button
- All your notes displayed in a responsive grid
- Delete buttons for each note

## Testing the API

You can also test the REST API directly:

```bash
# Get all notes
curl http://localhost:8080/notes

# Create a note
curl -X POST http://localhost:8080/notes \
  -H "Content-Type: application/json" \
  -d '{"title":"Test","description":"My first note"}'
```

## Common Issues

**MySQL Connection Failed?**
- Make sure MySQL is running
- Check username/password in application.properties
- Verify the database `notesdb` exists

**Port 8080 already in use?**
- Stop other applications using port 8080
- Or change the port in application.properties

**Frontend not loading?**
- Make sure you're accessing http://localhost:8080/index.html
- Check browser console for errors

## Project Structure Summary

```
backend/
├── src/main/java/com/notesapp/
│   ├── NotesappApplication.java       # Main app
│   ├── controller/NoteController.java # REST endpoints
│   ├── entity/Note.java               # Note model
│   └── repository/NoteRepository.java # Database access
├── src/main/resources/
│   ├── application.properties         # Config
│   └── static/index.html              # Frontend
└── pom.xml                            # Dependencies
```

## Next Steps

- Add update/edit functionality
- Implement user authentication
- Add search and filter features
- Deploy to production

Enjoy building with your Notes App! 🚀
