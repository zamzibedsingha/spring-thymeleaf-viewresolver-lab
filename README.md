# Spring Boot Custom ViewResolver Lab

## Student Information

- Name: รติมา สวัสดิ์นที
- Student ID: 673380055-9

---

## Lab Objective

This project demonstrates how to create a custom Thymeleaf ViewResolver in Spring Boot.

Instead of using the default

src/main/resources/templates/

this project configures Thymeleaf to load templates from

src/main/resources/custom-templates/

---

## Technologies

- Java 17
- Spring Boot 3.3.0
- Maven
- Thymeleaf

---

## Project Structure

src/main/java/com/example/demo
- DemoApplication.java
- config/ThymeleafConfig.java
- controller/HomeController.java

src/main/resources
- application.properties
- custom-templates/home.html

---

## How to Run

```bash
mvn spring-boot:run