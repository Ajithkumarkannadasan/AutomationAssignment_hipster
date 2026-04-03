# Framework Explanation

## Framework Design

The automation framework is implemented using **Selenium WebDriver with Java and Cucumber (BDD)**.

The framework follows the **Page Object Model (POM)** design pattern. Each page of the application is represented by a separate page class. These classes contain the page locators and reusable methods to interact with the UI.

The test scenarios are written using **Cucumber feature files**, which describe the test flow in Gherkin syntax. Step definition classes map these steps to the actual automation code.

Reusable utility functions such as waits, click actions, sending keys, and screenshots are implemented in a **WebDriverUtils class**. This helps avoid code duplication and improves maintainability.

Browser management is handled using **DriverFactory** and **Cucumber Hooks**. A new browser session is created before each scenario and closed after execution to maintain test isolation.

Test data such as the application URL, username, and password are stored in **config.properties** and accessed through a **ConfigReader utility class**.

Assertions are implemented using a reusable assertion utility to validate important checkpoints such as successful login and booking creation.

---

## Challenges Faced

One challenge during automation was handling **toast notifications** that appear briefly after creating a booking. Since these messages disappear quickly, explicit waits were used to capture and verify them before they vanish.

Another challenge was the **CAPTCHA present on the login page**. CAPTCHA is designed to prevent automation, so during test execution it is solved manually. In real test environments, CAPTCHA is usually disabled or replaced with test keys to allow full automation.

There was also an issue with **WebDriver session management between scenarios**. This was resolved by properly resetting the WebDriver instance in the DriverFactory after quitting the browser.

---

## Improvements if More Time Was Available

If more time were available, the framework could be improved in several ways:

* Implement **parallel test execution** to reduce execution time.
* Add **advanced reporting** such as Extent Reports.
* Integrate the tests with a **CI/CD pipeline** like Jenkins.
* Add more **negative test scenarios** for booking and payment flows.
* Implement **data-driven testing** using external data sources such as Excel or JSON files.
* Implement rerun functionality for failed scenarios so that failed tests can be executed again automatically to confirm whether failures are due to application defects or temporary execution issues.

