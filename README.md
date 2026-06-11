# GetCalley Automation Testing Framework

## Overview

This project is an automated testing framework developed for the GetCalley web application using Selenium WebDriver, Java, TestNG, and the Page Object Model (POM) design pattern.

The framework automates critical user workflows including login functionality, CSV file upload, and validation of uploaded records. The objective is to improve test efficiency, reduce manual effort, and ensure application quality through repeatable automated tests.

## Tech Stack


* Java
* Selenium WebDriver
* TestNG
* Maven
* Page Object Model (POM)
* Apache POI (if Excel is used)
* CSV Data Handling

## Project Structure

src/test/java
├── Pompages

│   ├── LoginPage.java

│   └── CsvUploadPage.java

│
├── TestCases

│   ├── LoginTest.java

│   └── CsvUploadTest.java
│
├── Utilities


│   ├── BaseClass.java

│   └── ConfigReader.java

│
└── TestData

    └── sample.csv


## Features

* Automated Login Validation
* CSV File Upload Automation
* Page Object Model Implementation
* Reusable WebDriver Setup
* Explicit Wait Handling
* TestNG Test Execution
* Maven Dependency Management
* Detailed Test Reports

## Prerequisites

* Java JDK 11 or higher
* Maven
* Chrome Browser
* ChromeDriver (compatible version)

## Installation

Clone the repository:

git clone <repository-url>

Navigate to project directory:

cd GetCalley

Install dependencies:

mvn clean install

## Running Tests

Execute all tests:

mvn test

Execute TestNG suite:

testng.xml

## Test Scenario Covered

### Login Test

1. Open application
2. Enter valid credentials
3. Verify successful login

### CSV Upload Test

1. Navigate to upload page
2. Select CSV file
3. Upload file
4. Verify upload success message
5. Validate uploaded records

## Sample Test Data

CSV file contains sample records used for upload validation during test execution.

## Reporting

Test execution results are available through:

* TestNG Reports
* Console Logs

## Author

Bhagyadhar

## Future Enhancements

* Extent Reports Integration
* Jenkins CI/CD Integration
* Cross Browser Testing
* Data Driven Testing
* Parallel Test Execution
