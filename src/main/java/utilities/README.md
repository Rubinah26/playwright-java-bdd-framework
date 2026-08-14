Playwright Java BDD Automation Framework
Overview

A reusable Java test automation framework built with Playwright, Cucumber BDD, TestNG, and Maven.

The framework supports UI automation, REST API testing, and SQL/JDBC database validation using a maintainable Page Object Model structure.

Tech Stack
Java 17
Playwright
Cucumber BDD
TestNG
Maven
REST API
SQL / JDBC
Git / GitHub
Framework Structure
PlaywrightJava
│
├── src
│   ├── main/java
│   │   ├── api
│   │   ├── database
│   │   ├── page
│   │   └── utilities
│   │
│   └── test
│       ├── java
│       │   ├── runner
│       │   └── stepDefinitions
│       │
│       └── resources
│           ├── features
│           └── config.properties
│
├── pom.xml
└── README.md
Key Features
Playwright UI automation
Cucumber BDD
Page Object Model
REST API validation
SQL/JDBC database validation
Maven test execution
Cucumber HTML reporting
Run Tests
mvn clean test

Goal: A clean, reusable automation framework for UI, API, and database testing.