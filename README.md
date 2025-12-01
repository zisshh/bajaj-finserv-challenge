# Bajaj Finserv Health - Java Qualifier

Spring Boot application for Bajaj Finserv Health Qualifier 1 challenge.

## Author
- **Name:** Thakur Divyansh
- **Registration No:** 22BCI0101
- **Email:** thkrdiv@gmail.com

## What This Application Does

1. On startup, sends a POST request to generate a webhook
2. Receives webhook URL and JWT access token
3. Solves SQL Question 1 (based on odd regNo ending)
4. Submits the SQL solution via authenticated POST request

## SQL Problem Solved

**Question 1:** Find the highest salaried employee per department, excluding payments made on the 1st day of any month.

Output columns: DEPARTMENT_NAME, SALARY, EMPLOYEE_NAME, AGE

## How to Run

### Using the JAR file
```bash
java -jar target/bajaj-finserv-challenge.jar
```

### Building from source
```bash
./mvnw clean package -DskipTests
java -jar target/bajaj-finserv-challenge.jar
```

## Requirements
- Java 17 or higher

## JAR Download
[Download JAR](target/bajaj-finserv-challenge.jar)

