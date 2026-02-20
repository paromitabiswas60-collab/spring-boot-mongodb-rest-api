# Spring Boot MongoDB REST API

This is a simple CRUD REST API built using Spring Boot and MongoDB.

The project demonstrates how to integrate MongoDB with Spring Boot using a clean layered architecture.

## Tech Stack
- Java
- Spring Boot
- Spring Data MongoDB
- MongoDB
- Maven

## Features
- Create Journal Entry
- Get All Entries
- Get Entry By ID
- Update Entry
- Delete Entry
- Search By Title

## Project Structure
controller → Handles API requests  
service → Business logic  
repository → MongoDB data access  
entity → MongoDB document mapping  

## How To Run
1. Start MongoDB.
2. Run the Spring Boot application.
3. Use Postman to test APIs.

## Sample POST Request
```json
{
  "title": "Morning",
  "content": "I woke up feeling refreshed."
}
