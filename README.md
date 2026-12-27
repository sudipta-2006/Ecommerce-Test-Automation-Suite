# E-Commerce End-to-End Test Automation Framework

A Java-based test automation framework designed to validate the core functionalities of an e-commerce web application using Selenium WebDriver, TestNG, and Maven.

The project follows the **Page Object Model (POM)** design pattern to maintain reusable, readable, and maintainable automation code.

## Project Overview

This framework automates important user workflows on the SauceDemo e-commerce application, including login, product selection, cart operations, and checkout.

It also includes a test execution dashboard that displays test results and maintains execution history with screenshot evidence.

## Technology Stack

- **Programming Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Testing Framework:** TestNG
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Browser:** Google Chrome
- **Version Control:** Git and GitHub
- **Dashboard:** HTML, CSS, JavaScript
- **Test Data / Reports:** JSON

## Automated Test Scenarios

| Test Case | Description |
|---|---|
| `validLoginTest` | Verifies login with valid credentials |
| `invalidLoginTest` | Verifies login with invalid credentials |
| `addProductToCartTest` | Verifies adding a product to the cart |
| `multipleProductsInCartTest` | Verifies adding multiple products |
| `removeProductFromCartTest` | Verifies removing a product from the cart |
| `completeCheckoutTest` | Verifies the checkout workflow |

## Framework Architecture

```text
Ecommerce-Test-Automation-Suite/
│
├── src/
│   ├── main/
│   │   └── resources/
│   │       └── dashboard/
│   │           ├── index.html
│   │           ├── test-results.json
│   │           ├── test-history.json
│   │           └── screenshots/
│   │
│   └── test/
│       └── java/
│           ├── listeners/
│           │   └── ResultsListener.java
│           ├── page/
│           │   ├── LoginPage.java
│           │   ├── InventoryPage.java
│           │   ├── CartPage.java
│           │   └── CheckoutPage.java
│           ├── tests/
│           │   ├── LoginTest.java
│           │   ├── CartTest.java
│           │   └── CheckoutTest.java
│           └── utils/
│               └── DemoController.java
│
├── pom.xml
├── testng.xml
└── README.md
```

## Prerequisites

Make sure the following tools are installed:

- Java JDK
- Apache Maven
- Google Chrome
- IntelliJ IDEA (recommended)

## How to Run the Tests

**1. Clone the repository**

```bash
git clone https://github.com/sudipta-2006/Ecommerce-Test-Automation-Suite.git
```

**2. Navigate to the project directory**

```bash
cd Ecommerce-Test-Automation-Suite
```

**3. Execute the complete test suite**

```bash
mvn clean test
```

## Test Execution Dashboard

The project includes a dashboard for viewing automated test execution results.

To start the dashboard locally, open a terminal in the project root and run:

```bash
python -m http.server 8000
```

Open the following URL in your browser:

```text
http://localhost:8000/src/main/resources/dashboard/
```

The dashboard provides:

- Total, passed, failed, and skipped test counts
- Test execution history
- Failure information
- Screenshot evidence for failed tests

## Current Project Status

- Selenium WebDriver automation implemented.
- Page Object Model structure implemented.
- TestNG test execution configured.
- Six automated test scenarios implemented.
- JSON-based test reporting integrated.
- Execution dashboard developed.
- Screenshot capture integrated for failed tests.

## Future Enhancements

- API automation using REST Assured
- Behaviour-Driven Development (BDD) using Cucumber
- Continuous Integration using GitHub Actions
- Advanced reporting using Allure Reports
- Intelligent test failure analysis

## Author

**Sudipta Adhikari**

B.Tech Information Technology Student

GitHub: https://github.com/sudipta-2006