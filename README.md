# Selenium WebDriver Automation Framework

This repository contains an automated test suite for the **PHP Travels Demo** application (http://www.kurs-selenium.pl/demo/). The framework is designed using **Java** and **Selenium WebDriver**, following the **Page Object Model (POM)** design pattern and industry best practices for scalability and maintainability.

## 🏗 Project Architecture & Key Features

The framework was built with a focus on stability (`Thread Safety`) and clean code principles.

* **Page Object Model (POM):** Separation of web elements/locators from test logic for better maintainability.
* **Parallel Execution:** Implemented using `ThreadLocal<WebDriver>` in `DriverFactory`, allowing multiple tests to run simultaneously without session conflicts.
* **Data-Driven Testing:** Integration with **Apache POI** to read test data from Excel files (`.xlsx`).
* **Dynamic Data Generation:** Utilizes **JavaFaker** to generate random user data (names, emails) for sign-up scenarios, ensuring fresh data for every run.
* **Robust Reporting:** Integrated **ExtentReports** with a custom `TestListener`. It automatically captures screenshots and logs them into the report upon test failure.
* **Configuration:** Browser and environment settings are managed via `src/test/resources/config.properties`.
* **Fluent Interface:** Page methods return page objects, allowing for method chaining in test classes.

## 🛠 Tech Stack

The project relies on the following technologies and libraries (managed via Maven):

* **Language:** Java 21
* **Core Automation:** Selenium WebDriver (v4.x)
* **Test Runner:** TestNG (v7.x)
* **Build Tool:** Maven
* **Reporting:** ExtentReports 5
* **Logging:** Log4j2
* **Utilities:** Apache POI (Excel), JavaFaker

## 📂 Project Structure
```text
src
├── main
│   └── resources           # Empty
├── test
│   ├── java
│   │   └── pl.seleniumdemo
│   │       ├── model       # Data Models (POJO classes like User)
│   │       ├── pages       # Page Object Classes (Locators & Methods)
│   │       ├── tests       # Test Classes (Test logic & Assertions)
│   │       └── utils       # Utilities (DriverFactory, ExcelReader, etc.)
│   └── resources
│       ├── testData.xlsx   # Data for Data Driven Tests
│       ├── config.properties
│       └── log4j2.xml
├── pom.xml                 # Maven Dependencies
├── testng.xml              # Test Suite Configuration (Parallel execution)
└── README.md
