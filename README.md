# OpenCart - Cucumber Automation Framework

## Project Overview

This project is an automated testing framework developed using Selenium WebDriver and Cucumber BDD with Java.

The framework automates the login functionality of the OpenCart application, covering both valid and invalid login scenarios. It follows the Page Object Model (POM) design pattern to maintain a separation between test logic and web element interactions.

## Technologies Used

- Java
- Selenium WebDriver
- Cucumber BDD
- JUnit
- Maven
- Page Object Model (POM)
- Microsoft Edge WebDriver
- Gherkin

## Project Structure

```text
CucumberMiniProjectonEComWebsite
│
├── src
│   └── test
│       ├── java
│       │   ├── StepDefinitionsForECom
│       │   │   └── StepDefsForValidInvalid.java
│       │   │
│       │   ├── POMForWebElements
│       │   │   └── POMForFindingWebElements.java
│       │   │
│       │   └── Drivers
│       │
│       └── resources
│           └── features
│               └── LoginAndInvalid.feature
│
├── pom.xml
├── .gitignore
└── README.md
```

## Test Scenarios

### 1. Valid Login
- Enter valid email address and password.
- Click the login button.
- Verify successful login by checking the Logout link.

### 2. Invalid Login
- Enter invalid email address and password.
- Click the login button.
- Capture the displayed error message.
- Compare the actual error message with the expected message.

## Framework Implementation

- **BDD Approach:** Cucumber and Gherkin are used to write test scenarios in a readable format.
- **Page Object Model:** Web locators and page interactions are maintained separately from step definitions.
- **Scenario Outline:** Used to execute multiple test data combinations.
- **Assertions:** JUnit assertions are used to validate test results.
- **Hooks:** Cucumber Before and After hooks are used for browser setup and teardown.
- **Maven:** Used for project dependency management and test execution.

## Prerequisites

Make sure the following are installed:

- Java JDK
- Maven
- Microsoft Edge browser
- Compatible Microsoft Edge WebDriver
- Eclipse IDE (optional)

## How to Execute

1. Clone this repository:
   git clone https://github.com/PreethamRaj223/OpenCart---Cucumber---AutomationFramework.git

2. Navigate to the project directory:
   cd OpenCart---Cucumber---AutomationFramework
   
3. Install Maven dependencies:
   mvn clean install

4. Execute the test suite:
   mvn test


## Application Under Test

OpenCart Demo Website:

https://naveenautomationlabs.com/opencart/index.php?route=account/login

## Author

Preetham Raj

## Future Enhancements

- Integration of automated test execution reports.
- Implementation of parallel test execution.
- Integration with CI/CD pipelines.
- Expansion of test coverage for additional OpenCart functionalities.

