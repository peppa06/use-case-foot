# Use case foot

This project runs on Java 21

## Requirements
It uses Docker so you need to have it installed on your machine. 
Check you have no process running on port 8080

## Run
Open your terminal in your project folder and run 
``docker compose up --build``
Then you can test the routes on swagger directly http://localhost:8080/swagger-ui/index.html

## Test
Open your terminal in your project folder and run 
``mvn test``