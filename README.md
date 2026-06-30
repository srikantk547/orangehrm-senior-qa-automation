# OrangeHRM Senior QA Automation Framework

## Overview

This project is a Selenium Java automation framework developed for the OrangeHRM Senior QA Automation assignment.

The framework follows the Page Object Model (POM) design pattern and demonstrates maintainable UI automation with reusable utilities, configuration management, reporting, retry logic, and CI integration.

---

## Features

- Selenium WebDriver with Java
- TestNG Test Framework
- Page Object Model (POM)
- JSON Test Data Management
- Multi-environment Configuration
- Explicit Waits (Smart Waits)
- Retry Analyzer for Failed Tests
- Extent HTML Reporting
- Screenshot Capture on Failures
- WebDriverManager Integration
- GitHub Actions CI Workflow

---

## Tech Stack

| Technology | Version |
|------------|----------|
| Java | 17 |
| Selenium | 4.33.0 |
| TestNG | 7.10.2 |
| Maven | 3.x |
| WebDriverManager | 6.x |
| Jackson | 2.17.x |
| Extent Reports | 5.x |
| GitHub Actions | Latest |

---

## Framework Architecture

```
OrangeHRM_Automation
│
├── .github
│   └── workflows
│       └── selenium.yml
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.orangehrm
│   │           ├── base
│   │           ├── config
│   │           ├── driver
│   │           ├── pages
│   │           ├── reports
│   │           └── utils
│   │
│   └── test
│       ├── java
│       │   └── com.orangehrm
│       │       ├── smoke
│       │       ├── regression
│       │       └── listeners
│       │
│       └── resources
│           ├── config
│           ├── files
│           └── testdata
```

---

## Test Coverage

### Smoke Tests

- Login Verification

### Regression Tests

- Employee Creation
- Image Upload
- Employee Data Validation

---

## Test Data

Test data is maintained using JSON files.

```
src/test/resources/testdata
```

Employee image is stored under:

```
src/test/resources/files
```

Environment properties are stored under:

```
src/test/resources/config
```

- qa.properties
- stage.properties
- prod.properties

---

## Reports

After execution, the framework generates:

- Extent HTML Report
- Screenshots (on failures)
- Console execution logs

Generated folders:

```
reports/
screenshots/
```

---

## Running the Tests

Run all tests

```bash
mvn clean test
```

Run a specific TestNG class

```bash
mvn -Dtest=LoginTest test
```

Or execute directly from IntelliJ using the TestNG runner.

---

## CI/CD

GitHub Actions workflow automatically:

- Builds the project
- Executes Maven tests
- Uploads reports
- Uploads screenshots

Workflow file:

```
.github/workflows/selenium.yml
```

---

## Design Highlights

- Page Object Model (POM)
- Reusable BasePage methods
- Centralized Driver Factory
- Environment-based configuration
- Retry Analyzer
- Screenshot Utility
- Extent Reporting
- Smart Explicit Waits

---

## Assumptions

- Chrome browser is installed.
- WebDriverManager downloads the required driver automatically.
- Test data is maintained in JSON format.
- Execution environment is configured using property files.

---

## Future Enhancements

- API automation integration
- Parallel execution
- Docker support
- Cross-browser execution
- Performance testing integration (K6)

---

## Author

Srikant K

Senior QA Automation Assignment