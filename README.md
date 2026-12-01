# Ecommerce Mobile Hybrid Automation Framework

## Project Overview

An Android mobile hybrid test automation framework using Appium, Java, Maven, and TestNG. The framework implements the Page Object Model (POM), reusable methods, centralized driver management, and mobile gesture automation to improve maintainability, scalability, and code reusability.

## Technologies Used

- Java
- Appium 3.1.2
- UiAutomator2 6.7.1
- Selenium WebDriver
- TestNG
- Maven
- Android Studio
- Appium Inspector
- Eclipse IDE
- Git and GitHub

## Framework Features

- Page Object Model (POM)
- Centralized driver initialization and cleanup
- Reusable page methods
- Separation of test logic and element locators
- Mobile gesture automation
- Portable application paths
- TestNG suite execution
- Automated assertions and validations

## Automated Test Cases

| Test Case | Status |
|---|---|
| Application Launch | Passed |
| Shopping Page Navigation | Passed |
| Required Name Validation | Passed |
| Country Selection | Passed |
| Add Product to Cart | Passed |
| Terms and Conditions | Passed |

## Test Results

| Metric | Result |
|---|---|
| Total Tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Skipped | 0 |
| Pass Rate | 100% |

## Test Environment

- Device: Google Pixel 4 Emulator
- Operating System: Android 11
- API Level: 30
- Architecture: x86_64
- Automation Driver: UiAutomator2
- Appium Server: http://127.0.0.1:4723

## Execution Instructions

1. Install the required dependencies.
2. Launch the Android emulator.
3. Start the Appium server.
4. Ensure the General Store APK is available at the configured location.
5. Import the Maven project into Eclipse.
6. Execute testng.xml as a TestNG Suite.
7. Review the test execution results.

## Author

**Brook Hassel**

Completed as part of the CloudBerry Automation training program using the provided course framework, adapted for Android mobile automation and reusable test execution.
