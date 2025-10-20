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
3. In the project directory, run: mvn spring-boot:run
4. Access the API at `http://localhost:8080`

## API Endpoints
- `PUT /tasks` – Create task
- `GET /tasks` – List tasks
- `GET /tasks/search?name=foo` – Search tasks by name
- `DELETE /tasks/{id}` – Delete task
- `PUT /tasks/{id}/execute` – Run command attached to a task

## Screenshots
## Screenshots

### 1. Create Task
<img width="1770" height="919" alt="Screenshot 2025-10-20 193642" src="https://github.com/user-attachments/assets/c0f73d65-6e8a-44e1-bda3-afeb41e7fc1b" />


### 2. Execute Task
<img width="1391" height="728" alt="Screenshot 2025-10-20 193928" src="https://github.com/user-attachments/assets/fc28b200-3f3e-4ef4-8801-36a09815e633" />


### 3. Get Output
<img width="1737" height="812" alt="Screenshot 2025-10-20 193755" src="https://github.com/user-attachments/assets/835e0f6e-452b-46d1-a97c-27ca13500785" />



### 4. Search Task

<img width="1745" height="485" alt="Screenshot 2025-10-20 193851" src="https://github.com/user-attachments/assets/922e9b2b-9655-497f-b2fb-166537158a12" />

### 5. Delete Task
<img width="1035" height="365" alt="Screenshot 2025-10-20 194036" src="https://github.com/user-attachments/assets/74086e7d-483e-42ff-8aaf-8598a6b9cd49" />


## Example API Usage

**Create Task:**  
PUT `/tasks`

**Get All Tasks:**  
GET `/tasks`
