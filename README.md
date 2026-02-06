# End-to-End Test Automation Framework  
Automation Exercise Platform

## Project Overview
This project is an End-to-End Test Automation Framework developed for the
Automation Exercise application. It covers both UI and API testing using
industry-standard tools and best practices.

The framework follows the Page Object Model (POM) design pattern and supports
parallel execution and Allure reporting.

---

## Target Application
- UI: https://automationexercise.com
- UI Test Cases: https://automationexercise.com/test_cases
- API List: https://automationexercise.com/api_list

---

## Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Rest Assured
- Maven
- Allure Reporting
- Page Object Model (POM)

---

## Project Structure
src
├── main
│ └── java
│ ├── base
│ ├── pages
│ └── utils
└── test
└── java
├── ui
└── api



---

## UI Test Cases Automated (10)

1. UI-01 Register User  
2. UI-02 Login User with correct email and password  
3. UI-03 Login User with incorrect email and password  
4. UI-04 Logout User  
5. UI-05 Register User with existing email  
6. UI-06 Contact Us Form  
7. UI-07 Verify Test Cases Page  
8. UI-08 Verify All Products and product detail page  
9. UI-09 Search Product  
10. UI-10 Verify Subscription in home page  

---

## API Test Cases Automated (10)

1. API-01 GET All Products List  
2. API-02 POST To All Products List  
3. API-03 GET All Brands List  
4. API-04 PUT To All Brands List  
5. API-05 POST To Search Product  
6. API-06 POST To Verify Login with valid details  
7. API-07 POST To Verify Login without email  
8. API-08 POST To Verify Login without password  
9. API-09 DELETE To Verify Login  
10. API-10 POST To Create/Register User Account  

---

## Parallel Execution
- UI and API tests are executed in parallel using TestNG.
- Configuration is defined in `testng.xml`.

---

## Reporting
- All tests generate Allure reports.
- Reports include:
  - Test steps
  - Screenshots for failed UI tests
  - API request and response attachments

---

## How to Run the Tests

### Run all tests
```bash
mvn clean test
