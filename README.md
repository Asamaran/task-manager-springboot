# task-manager-springboot
# Task Manager (Spring Boot)

A simple Task Manager REST API built with Spring Boot, JPA, and H2 database.  
Supports CRUD operations: create, read, update, delete tasks.

## Features
- Create, Read, Update, Delete tasks
- In-memory H2 database (auto resets on restart)
- RESTful API tested with Postman

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Data JPA
- H2 Database

## Endpoints
- GET `/api/tasks` → Get all tasks
- GET `/api/tasks/{id}` → Get task by ID
- POST `/api/tasks` → Create new task
- PUT `/api/tasks/{id}` → Update task
- DELETE `/api/tasks/{id}` → Delete task
