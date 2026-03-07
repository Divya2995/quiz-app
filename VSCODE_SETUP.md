# How to Open This Project in VS Code

## Method 1: From Terminal
```bash
cd ~/Downloads/notes-app
code .
```

## Method 2: From VS Code
1. Open VS Code
2. File → Open Folder
3. Navigate to `notes-app` folder
4. Click "Open"

## Recommended VS Code Extensions

Install these for better Java development:

1. **Extension Pack for Java** (Microsoft)
   - Includes: Language Support, Debugger, Test Runner, Maven, Project Manager

2. **Spring Boot Extension Pack** (VMware)
   - Spring Boot Tools
   - Spring Initializr
   - Spring Boot Dashboard

3. **MySQL** (cweijan)
   - Database management inside VS Code

## How to Install Extensions

1. Open VS Code
2. Click Extensions icon (left sidebar) or press `Cmd+Shift+X`
3. Search for extension name
4. Click "Install"

## Running the Application in VS Code

### Option 1: Using Terminal
```bash
cd backend
./mvnw spring-boot:run
```

### Option 2: Using Spring Boot Dashboard
1. Install Spring Boot Extension Pack
2. Look for "Spring Boot Dashboard" in left sidebar
3. Click the play button next to your app

### Option 3: Using Run Configuration
1. Open `NotesappApplication.java`
2. Click "Run" above the main method
3. Or press `F5`

## Project Structure in VS Code

```
notes-app/
├── backend/
│   ├── src/main/java/com/notesapp/
│   │   ├── NotesappApplication.java
│   │   ├── controller/
│   │   ├── entity/
│   │   └── repository/
│   ├── src/main/resources/
│   │   ├── application.properties
│   │   └── static/
│   │       ├── index.html
│   │       ├── login.html
│   │       └── register.html
│   └── pom.xml
└── frontend/ (optional separate frontend files)
```

## Useful VS Code Shortcuts

- `Cmd+P` - Quick file open
- `Cmd+Shift+P` - Command palette
- `Cmd+B` - Toggle sidebar
- `Ctrl+` ` - Toggle terminal
- `F5` - Start debugging
- `Cmd+Shift+F` - Search in all files

## Troubleshooting

**Java not found?**
- Install Java 17 or higher
- Set JAVA_HOME environment variable

**Maven not working?**
- Use the included Maven wrapper: `./mvnw`
- Or install Maven globally

**Port 8080 already in use?**
- Stop other processes: `lsof -ti:8080 | xargs kill -9`
- Or change port in `application.properties`
