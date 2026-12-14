# CodeCraftHub Learning Management System

A simple REST API for tracking your learning goals and courses, built with
Java and Spring Boot. Course data is stored in a plain JSON file — no database
needed and no authentication.

## Features

- Complete CRUD operations for course management (`POST`, `GET`, `GET by id`, `PUT`, `DELETE`)
- JSON file-based storage (`courses.json`, auto-created if missing), powered by Jackson
- Each course has: `id`, `name`, `description`, `target_date` (`YYYY-MM-DD`),
  `status` ("Not Started", "In Progress" or "Completed") and auto-generated `created_at`
- Proper error handling: missing required fields, invalid status, course not found,
  and file read/write errors return consistent `{ "success": false, "error": "..." }` bodies
- Bonus endpoints: `/api/courses/stats` and `/api/courses/search?q=term`

## Installation

1. Clone or download the project
2. Install Java JDK 17 or higher
3. Install Maven (if not already installed)

## Running the Application

Navigate to the project directory and run:

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/codecrafthub-0.0.1-SNAPSHOT.jar
```

The API will be available at http://localhost:8080

## API Endpoints

### 1. Add a Course — `POST /api/courses`

Request body:

```json
{
  "name": "Python Basics",
  "description": "Learn Python fundamentals",
  "target_date": "2025-12-31",
  "status": "Not Started"
}
```

Response (`201`): `{ "success": true, "message": "Course added successfully", "course": { ... } }`

### 2. Get All Courses — `GET /api/courses`

### 3. Get Specific Course — `GET /api/courses/{id}`

### 4. Update Course — `PUT /api/courses/{id}`

Request body (all fields optional):

```json
{
  "status": "In Progress"
}
```

### 5. Delete Course — `DELETE /api/courses/{id}`

### Bonus

- `GET /api/courses/stats` — total and per-status counts
- `GET /api/courses/search?q=term` — search in name/description

## Testing

Use the provided curl commands or import the Postman collection to test all endpoints.

## Dashboard (frontend)

`dashboard.html` in the project root is a self-contained web dashboard
(single file, embedded CSS + vanilla JS, no frameworks) that talks to this API:

- Add-course form, course card list, inline editing, delete with confirmation
- Loading spinner, success/error messages (including backend error details)
- Responsive layout; calls `http://localhost:8080/api/courses`

To use it: start the backend (`mvn spring-boot:run`), then open `dashboard.html`
with Live Server (right-click → *Open with Live Server*) or simply open the file
in your browser — the API allows cross-origin calls (`@CrossOrigin`) for this.
If the backend runs on another host/port, change `API_BASE_URL` at the top of the
script in `dashboard.html`.

## Troubleshooting

**Problem: "JAVA_HOME not set"**
Solution: Set the `JAVA_HOME` environment variable to your JDK installation path.

**Problem: "Port already in use"**
Solution: Stop other applications using port 8080 or change the port in `application.properties`
(e.g. `server.port=8081`).

## Project Structure

```
codecrafthub/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/codecrafthub/
│       │       ├── CodeCraftHubApplication.java
│       │       ├── controller/
│       │       ├── model/
│       │       └── service/
│       └── resources/
├── courses.json     # Data storage (auto-created)
└── pom.xml          # Dependencies
```
