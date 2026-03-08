# JDBC Maven Payroll Project

This project demonstrates how to perform **CRUD (Create, Read, Update, Delete)** operations on a MySQL database using **Java, JDBC, and Maven**.

## Technologies Used
- Java
- Maven
- JDBC
- MySQL

## Database Setup

Run the following SQL commands to set up the database:


CREATE DATABASE payroll_service;

USE payroll_service;

CREATE TABLE employee (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    salary DOUBLE NOT NULL
);
Features

Add new employees

Update employee salaries

Delete employees

Retrieve and display all employees

Project Structure

DBConnection.java — Handles the database connection

EmployeeDAO.java — Contains CRUD operations

Main.java — Entry point for running the application

How to Run

Clone the repository:

git clone <repository_url>

Open the project in your preferred IDE.

Update the MySQL username and password in DBConnection.java:

String url = "jdbc:mysql://localhost:3306/payroll_service";
String username = "your_mysql_username";
String password = "your_mysql_password";

Build the project using Maven:

mvn clean install

Run Main.java to start the application.