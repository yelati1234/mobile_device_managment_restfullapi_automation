# Mobile Device Management API Automation

Automation framework for restful-api.dev using Java and Cucumber BDD.

## Tech Stack
- Java 11
- Maven
- Cucumber 7
- REST Assured
- JUnit 4

## How to Run

Run all tests:
```bash
mvn clean test
```

Run a single test:
```bash
mvn clean test -Dcucumber.filter.tags="@TC01"
```

## Test Report

Report is generated at `target/cucumber-report.html` after running tests.

## API Under Test

`https://api.restful-api.dev`