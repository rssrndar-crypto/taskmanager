# TaskBoard Pro - Full Stack Task Manager

A modern, full-stack Kanban-style task management application built with Java Spring Boot and vanilla JavaScript.

## Features

- **Kanban Board**: Drag and drop cards between columns
- **Card Management**: Create, edit, delete cards with priorities, due dates, assignees, labels, checklists, and comments
- **Column Management**: Add, edit, delete columns
- **Filtering & Sorting**: Filter by priority, labels, search text; sort by various criteria
- **Views**: Board view and list view
- **Activity Log**: Track changes and actions
- **Responsive Design**: Modern dark UI with smooth animations

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.2, Spring Data JPA, H2 Database
- **Frontend**: Vanilla JavaScript, HTML5, CSS3
- **Database**: H2 (in-memory for development)

## Getting Started

### Prerequisites

- Java 17
- Maven 3.6+

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
5. Open your browser and go to `http://localhost:8080`

The application will start with sample data including columns and cards.

## API Endpoints

- `GET /api/columns` - Get all columns
- `POST /api/columns` - Create a new column
- `PUT /api/columns/{id}` - Update a column
- `DELETE /api/columns/{id}` - Delete a column
- `GET /api/cards` - Get all cards
- `GET /api/cards/column/{colId}` - Get cards by column
- `POST /api/cards` - Create a new card
- `PUT /api/cards/{id}` - Update a card
- `DELETE /api/cards/{id}` - Delete a card

## Database

The application uses H2 in-memory database. You can access the H2 console at `http://localhost:8080/h2-console` with:
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

## Development

The frontend is served as static files from `src/main/resources/static/`. All API calls are made to the backend using fetch API.

## Deploying as a College Project

You can deploy this Java Spring Boot app on a student-friendly platform such as Heroku, Railway, or Fly.io.

### Heroku Deployment

1. Create a new app on Heroku.
2. Connect your GitHub repository: `rssrndar-crypto/taskmanager`.
3. Use the following settings:
   - Build Command: `mvn -DskipTests clean package`
   - Start Command: `java -jar target/taskmanager-0.0.1-SNAPSHOT.jar`
4. Heroku will automatically set the `PORT` environment variable.

This repo already includes:
- `Procfile` for Heroku startup
- `system.properties` for Java 17
- `Dockerfile` for Docker-based deployment

### Railway / Fly.io Deployment

If you prefer Railway or Fly.io, use the same build and start commands and point the platform to the repo.

### Notes

This app uses an in-memory H2 database for demonstration purposes. For a production-ready college project, you can switch to PostgreSQL or MySQL and update the datasource settings.

## License

This project is for educational purposes.
