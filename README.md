# Automation Testing Assignment

## Project Overview

This project automates the **booking and checkout flow** of the Natureland application using **Selenium WebDriver with Java and Cucumber**.

The automation covers the process from **login → booking → checkout → payment**.

The framework follows the **Page Object Model (POM)** so that page elements and test logic are separated.
Reusable utilities and explicit waits are used to make the tests stable.

---

## Tools Used

* Java 21
* Selenium WebDriver 4.20.0
* Cucumber 7.18.0
* TestNG 7.10.2
* WebDriverManager 5.8.0
* Maven (build tool)

---

## Framework Design

The framework is structured using **Page Object Model**.

Each page has its own class where:

* Locators are stored
* Page actions are implemented

Common reusable actions such as click, sendKeys, waits, screenshot etc are implemented in **WebDriverUtils**.

Browser initialization and closing is handled using:

* `DriverFactory`
* `Cucumber Hooks`

Test data such as:

* application URL
* username
* password

are stored in **config.properties** and read using `ConfigReader`.

Assertions are handled through a reusable utility class.

---

## Project Structure

src/main/java

* base → DriverFactory
* pages → Page object classes
* utils → common reusable methods

src/test/java

* hooks → test setup and teardown
* stepdefinitions → cucumber step definitions
* runner → test runner class

src/test/resources

* features → cucumber feature files
* config.properties → test data

---

## Setup

1. Install **Java 21**
2. Install **Maven**
3. Open the project in **IntelliJ IDEA**
4. Run Maven install

```
mvn clean install
```

---

## Running Tests

Tests can be executed from the **TestRunner class**

```
src/test/java/org/runner/TestRunner.java
```

or using Maven:

```
mvn test
```

---

## Scenarios Automated

1. Login to application
2. Create booking with **2 services**
3. Create booking with **1 service**
4. Perform check-in and check-out
5. Add notes during checkout
6. Complete payment with partial and remaining payment

---

## Test Execution Report

After execution, the report will be available in:

```
target/cucumber-report.html
```

---

## Notes

* Explicit waits are used instead of Thread.sleep
* Test data is separated using config.properties
* Reusable utilities are used to keep code clean
* The login page contains a CAPTCHA. During automation execution it is solved manually.
* In a real test environment, CAPTCHA should be disabled or replaced with a test mechanism to allow full automation.
