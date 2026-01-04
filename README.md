# Spring Boot Thymeleaf CRUD Application

A simple **Spring Boot web application** built with **Thymeleaf** that demonstrates full **CRUD operations (Create, Read, Update, Delete)** on a `Personne` entity.
This project follows the **MVC architecture** and is designed for learning and demonstrating Spring Boot with Thymeleaf in a clean and structured way.

---

## Features

- Create a new person
- View the list of persons
- Update existing person information
- Delete a person
- Server-side rendering using Thymeleaf templates
- MVC architecture (Controller, Service, Model)
- Database persistence using Spring Data JPA

---

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web (MVC)
- Spring Data JPA
- Maven

### Frontend
- Thymeleaf
- HTML
- CSS

### Database
- H2 / MySQL / PostgreSQL (depending on configuration)

## Project Structure

ProjetThymeleaf/
├── src/main/java/com/example/ProjetThymeleaf
│ ├── controller/
│ │ └── PersonneController.java
│ ├── model/
│ │ └── Personne.java
│ ├── service/
│ │ └── PersonneService.java
│ └── ProjetThymeleafApplication.java
│
├── src/main/resources
│ ├── templates/
│ │ ├── addPerson.html
│ │ ├── ListPerson.html
│ │ └── test.html
│ └── application.properties
│
├── pom.xml
└── README.md


## How to Run the Project

### Prerequisites
- Java JDK 17+
- Maven

### Steps

1. Clone the repository:
   ```bash
   git clone https://github.com/abirouelhazi/springboot-thymeleaf-CRUD.git
   ```
2. Navigate to the project directory:
  ```bash
  cd springboot-thymeleaf-CRUD
  ```
3. Run the application:
  ```bash
  mvn spring-boot:run
  ```
4. Open your browser and go to:
  http://localhost:8080

## CRUD Pages
Add Person → create a new record
List Persons → display all persons
Edit Person → update existing data
Delete Person → remove a record

## Learning Objectives
Understand Spring Boot MVC architecture
Work with Thymeleaf templates
Implement CRUD operations with Spring Data JPA
Connect backend logic to frontend views
Organize a Spring Boot project professionally

## Author
Abir Ouelhazi

## Notes
This project is intended for learning and academic purposes and can be extended with:
Validation
Authentication
Pagination
Styling (Bootstrap)
