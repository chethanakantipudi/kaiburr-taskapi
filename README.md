# Kaiburr Task API

## Overview
Backend REST API for managing tasks, built with Spring Boot and MongoDB.

## Features
- Create, view, update, search, and delete tasks
- Each task stores an owner, command, and can record execution history
- Execution history includes status and output

## How to Run
1. Install Java 17+ and Maven
2. Setup MongoDB and create a database named `tasks`
3. In the project directory, run:
4. Access the API at `http://localhost:8080`

## API Endpoints
- `PUT /tasks` – Create task
- `GET /tasks` – List tasks
- `GET /tasks/search?name=foo` – Search tasks by name
- `DELETE /tasks/{id}` – Delete task
- `PUT /tasks/{id}/execute` – Run command attached to a task

## Author
- **Cheth** (your name)

## License
MIT (or as assigned)

## Screenshots
(Add screenshots for key workflows here.)
