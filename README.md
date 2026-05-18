# CodeCraftHub

A simple personalized learning platform for developers to track courses they want to learn. Built with Java and Spring Boot, using JSON file storage (no database required).

## Project Structure

```
codeCraftHub/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── codecrafthub/
│       │           ├── CodeCraftHubApplication.java    # Main Spring Boot application
│       │           ├── controller/
│       │           │   └── CourseController.java       # REST API endpoints
│       │           ├── model/
│       │           │   ├── Course.java                # Course entity
│       │           │   └── CourseStatus.java           # Course status enum
│       │           ├── service/
│       │           │   └── CourseService.java          # Business logic layer
│       │           └── storage/
│       │               └── JsonFileStorage.java        # JSON file operations
│       └── resources/
│           └── application.properties                 # Spring Boot configuration
├── data/
│   └── courses.json                                    # Course data storage
└── pom.xml                                             # Maven dependencies
```

## REST API Endpoints

### Get All Courses
- **GET** `/api/courses`
- Returns all courses in the system

### Get Course by ID
- **GET** `/api/courses/{id}`
- Returns a specific course by its ID

### Create Course
- **POST** `/api/courses`
- Creates a new course
- Request body example:
```json
{
  "name": "Spring Boot Fundamentals",
  "description": "Learn the basics of Spring Boot framework",
  "targetCompletionDate": "2024-06-30",
  "status": "NOT_STARTED"
}
```

### Update Course
- **PUT** `/api/courses/{id}`
- Updates an existing course
- Request body example:
```json
{
  "name": "Spring Boot Fundamentals",
  "description": "Learn the basics of Spring Boot framework",
  "targetCompletionDate": "2024-06-30",
  "status": "IN_PROGRESS"
}
```

### Delete Course
- **DELETE** `/api/courses/{id}`
- Deletes a course by its ID

### Get Courses by Status
- **GET** `/api/courses/status/{status}`
- Returns courses filtered by status (NOT_STARTED, IN_PROGRESS, COMPLETED)

## Course Data Model

Each course tracks:
- **id**: Unique identifier (auto-generated)
- **name**: Course name
- **description**: Course description
- **targetCompletionDate**: Target completion date (YYYY-MM-DD format)
- **status**: Current status (NOT_STARTED, IN_PROGRESS, COMPLETED)

## How to Run

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Steps

1. Navigate to the project directory:
```bash
cd C:/Users/ulysses.borges/Workspaces/meus/codeCraftHub
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## Testing the API

You can test the API using:
- **cURL**
- **Postman**
- **Any HTTP client**

### Example cURL Commands

Create a course:
```bash
curl -X POST http://localhost:8080/api/courses \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot Fundamentals",
    "description": "Learn the basics of Spring Boot framework",
    "targetCompletionDate": "2024-06-30",
    "status": "NOT_STARTED"
  }'
```

Get all courses:
```bash
curl http://localhost:8080/api/courses
```

Get course by ID:
```bash
curl http://localhost:8080/api/courses/{id}
```

Update course:
```bash
curl -X PUT http://localhost:8080/api/courses/{id} \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Spring Boot Fundamentals",
    "description": "Learn the basics of Spring Boot framework",
    "targetCompletionDate": "2024-06-30",
    "status": "IN_PROGRESS"
  }'
```

Delete course:
```bash
curl -X DELETE http://localhost:8080/api/courses/{id}
```

Get courses by status:
```bash
curl http://localhost:8080/api/courses/status/IN_PROGRESS
```

## JSON File Storage

Course data is stored in `data/courses.json`. The file is automatically created on first run if it doesn't exist. The JSON file stores an array of course objects with all their properties.

## Key Concepts for Beginners

1. **Spring Boot**: Framework that simplifies Java application development
2. **REST API**: Architectural style for web services using HTTP methods
3. **JSON**: Lightweight data interchange format
4. **MVC Pattern**: Model-View-Controller architecture
   - **Model**: Course.java (data structure)
   - **Controller**: CourseController.java (handles HTTP requests)
   - **Service**: CourseService.java (business logic)
5. **Dependency Injection**: Spring automatically manages object dependencies

## Learning Path

This project is designed to help you learn:
- Spring Boot basics and auto-configuration
- REST API design and implementation
- JSON serialization/deserialization with Jackson
- File I/O operations in Java
- Layered architecture (Controller → Service → Storage)
