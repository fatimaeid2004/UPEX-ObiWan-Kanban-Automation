# Test Plan – UPEX Obi Wan Kanban Task Management

| Document Information | Details |
|---|---|
| Document ID | TP-001 |
| Version | 1.1 |
| Status | Draft |
| Project Name | UPEX-ObiWan-Kanban-Automation |
| Application Name | UPEX Obi Wan |
| Application URL | https://obiwan.upexgalaxy.com/ |
| Login URL | https://obiwan.upexgalaxy.com/login |
| API Documentation | https://obiwan.upexgalaxy.com/api/docs |
| Prepared By | QA Team |

---

## 1. Introduction

This Test Plan defines the testing approach, scope, objectives, resources, and activities required to test the UPEX Obi Wan Kanban Task Management application.

The purpose of this document is to establish a structured testing process before implementing and executing the automation framework.

The project will focus on the **Private Padawan Kanban Board** and its related REST API.

Testing will cover the application's core functionalities, including:

- Application access and authentication.
- User registration and login.
- Dashboard and Kanban board operations.
- Task management.
- Task status and priority management.
- Data validation and access control.
- REST API operations.

Both UI and API testing will be included to evaluate application functionality from the user interface and backend API perspectives.

The testing approach will be based on the available Application Analysis, documented business rules, API documentation, and application behavior confirmed during exploration.

---

## 2. Test Objectives

The main objectives of this testing project are:

1. Validate the available application access methods.
2. Validate user registration and login functionality.
3. Validate authentication and access control behavior.
4. Validate dashboard accessibility and Kanban board functionality.
5. Validate task creation, retrieval, updating, and deletion.
6. Validate task status and priority management.
7. Validate task input rules and boundary conditions.
8. Validate task limits and data ownership.
9. Validate that task information remains consistent after updates and page refreshes.
10. Validate REST API endpoints and their responses.
11. Validate API authentication and authorization requirements.
12. Validate API request payloads and response data.
13. Identify application bugs and unexpected behavior.
14. Build a maintainable UI and API automation framework.
15. Generate clear test execution reports using Allure.

---

## 3. Test Scope

### 3.1 In Scope

The following functionalities are included in the initial testing scope.

| Module | Testing Scope |
|---|---|
| Application Access | Accessing the application through the available temporary board and registered account methods. |
| Registration | Successful registration and input validation. |
| Login | Successful login, invalid credentials, and authentication behavior. |
| Authentication | Access to authenticated functionality and handling of authentication tokens. |
| Dashboard | Dashboard accessibility and basic display verification. |
| Kanban Board | Board visibility, task organization, and status columns. |
| Task Creation | Creating tasks with valid and invalid data. |
| Task Retrieval | Retrieving and displaying existing tasks. |
| Task Updating | Updating task information, including title, description, status, and priority where supported. |
| Task Deletion | Deleting tasks and checking their removal. |
| Task Status | Changing task status between supported Kanban columns. |
| Task Priority | Handling supported task priorities: low, medium, and high. |
| Task Validation | Validating required fields, input length limits, and invalid task data. |
| Task Limit | Checking the documented maximum of 30 tasks per account. |
| Data Ownership | Checking that users can access and manage only their own tasks. |
| Board Organization | Checking task positions, ordering, and persistence after updates or refreshes. |
| UI Access Control | Checking access to protected functionality. |
| API Authentication | Testing registration, login, and authenticated API access. |
| API Task Management | Testing task creation, retrieval, updating, deletion, and status updates through API endpoints. |
| API Response Validation | Checking response status codes, response bodies, and returned data. |
| API Authorization | Checking authentication requirements for protected endpoints. |
| API Data Validation | Checking valid and invalid request payloads and boundary values. |

### 3.2 Out of Scope

The following areas are excluded from the initial testing scope:

1. Academy Practice Components and their individual UI exercises.
2. Performance and load testing.
3. Security penetration testing.
4. Accessibility testing.
5. Testing third-party integrations, if any.
6. Direct database testing and database modifications.
7. Features that are not available or documented in the application.
8. Mobile application testing, as the current project focuses on the web application.
9. Cross-browser UI testing beyond Google Chrome.

Any additional functionality identified during exploration may be reviewed and added to the scope when appropriate.

---

## 4. Test Strategy

The project will follow a combination of manual testing, UI automation, and API testing.

### 4.1 Manual Testing

Manual testing will be performed initially to understand the application behavior and confirm the expected results before preparing detailed test cases and automation scripts.

The manual testing activities will include:

- Application exploration.
- Functional testing.
- Positive testing.
- Negative testing.
- Boundary value testing.
- Input validation testing.
- Exploratory testing.
- UI testing.
- Manual API testing.
- Regression testing.

Test scenarios and test cases will be prepared based on documented requirements, business rules, and behavior confirmed during exploration.

Any undocumented or unclear behavior will be recorded for further investigation instead of being treated as a confirmed expected result.

### 4.2 UI Automation Testing

UI automation will focus on stable and repeatable user workflows.

The UI automation framework will use:

- Java 25.
- Selenium WebDriver 4.
- TestNG.
- Page Object Model (POM).
- Allure Reports.
- Selenium Manager.
- Google Chrome.

The UI automation scope will include selected scenarios related to:

- Registration and login.
- Dashboard access.
- Kanban board visibility.
- Task creation and management.
- Task status and priority changes.
- Input validation.
- Access control.
- Important regression scenarios.

### 4.3 API Testing and Automation

API testing will be performed manually during the initial investigation and later automated using REST Assured and TestNG.

The API testing scope will include:

- Authentication endpoints.
- Task management endpoints.
- Request payload validation.
- Response body validation.
- HTTP status code validation.
- Authentication and authorization.
- Invalid and missing request data.
- Task ownership and data consistency.
- API integration between related operations.

API tests will be executed independently of browser-based UI tests.

### 4.4 Automation Framework Technologies

| Component | Technology |
|---|---|
| Programming Language | Java 25 |
| Build Management | Maven |
| UI Automation | Selenium WebDriver 4 |
| API Automation | REST Assured |
| Test Framework | TestNG |
| Design Pattern | Page Object Model (POM) for UI tests |
| Reporting | Allure Reports |
| Browser Management | Selenium Manager |
| Browser | Google Chrome |
| Version Control | Git |
| Remote Repository | GitHub |

The automation framework will be designed to support:

- Reusable page classes and methods.
- Reusable API request specifications and response validation.
- Centralized configuration.
- Reusable test utilities.
- Test execution management.
- Failure screenshots for UI tests.
- API request and response validation.
- Allure reporting.
- Maintainable and readable test code.

### 4.5 Test Types

| Test Type | Purpose |
|---|---|
| Functional Testing | Check that application features work according to requirements. |
| Positive Testing | Check behavior using valid inputs. |
| Negative Testing | Check behavior using invalid inputs. |
| Boundary Value Testing | Check behavior at and around input limits. |
| UI Testing | Check the user interface and visible elements. |
| API Testing | Check API endpoints, requests, responses, and backend behavior. |
| API Integration Testing | Check interactions between related API operations. |
| Regression Testing | Check that existing functionality remains working after changes. |
| Smoke Testing | Check that the main application functionalities are accessible. |
| Exploratory Testing | Discover unexpected behavior and additional scenarios. |

---

## 5. Test Environment

### 5.1 Application Environment

| Item | Details |
|---|---|
| Application | UPEX Obi Wan |
| Environment | Hosted Web Application |
| Application URL | https://obiwan.upexgalaxy.com/ |
| Login URL | https://obiwan.upexgalaxy.com/login |
| API Documentation | https://obiwan.upexgalaxy.com/api/docs |
| Test Data | Dedicated test accounts and tasks |
| Network | Internet Connection Required |

### 5.2 Automation Environment

| Component | Configuration |
|---|---|
| Operating System | Windows |
| Programming Language | Java 25 |
| Build Tool | Maven |
| UI Automation Tool | Selenium WebDriver 4 |
| API Automation Tool | REST Assured |
| Test Framework | TestNG |
| Reporting Tool | Allure |
| Browser | Google Chrome |
| IDE | IntelliJ IDEA |
| Version Control | Git and GitHub |

### 5.3 Browser Coverage

Google Chrome will be the primary and only supported browser for UI automation in the initial project scope.

| Browser | Execution Strategy |
|---|---|
| Google Chrome | Primary and only supported browser. |

All UI automation development and execution will be performed using Google Chrome.

API tests will be executed independently of browser configuration.

---

## 6. Test Data Management

Test data will be prepared and managed to ensure reliable and repeatable test execution.

The required test data may include:

- Valid user registration information.
- Existing user credentials.
- Invalid user credentials.
- Duplicate registration information.
- Valid task information.
- Invalid task information.
- Task titles at and around the documented length limits.
- Task descriptions at and around the documented length limits.
- Tasks with different priorities.
- Tasks with different statuses.
- Existing task IDs for update and deletion scenarios.
- Authentication tokens for protected API requests.
- Invalid, missing, and expired authentication tokens.
- Valid and invalid API request payloads.
- Multiple test accounts for access control and ownership scenarios.

### 6.1 Documented Data Constraints

The following documented constraints will guide initial test data preparation:

| Data Element | Documented Rule |
|---|---|
| User Name | Minimum 2 characters. |
| Password | Minimum 6 characters. |
| Task Title | Required, minimum 1 character, maximum 200 characters. |
| Task Description | Optional, maximum 2000 characters. |
| Task Status | backlog, in_progress, done. |
| Task Priority | low, medium, high. |
| Maximum Tasks | 30 tasks per account. |
| Authentication Token | JWT token with a documented 24-hour expiration period. |

Additional validation rules, such as email format and duplicate email handling, will be confirmed during application exploration.

### 6.2 Test Data Guidelines

1. Use dedicated test accounts whenever possible.
2. Avoid depending on previously created data unless the test requires it.
3. Create independent test data for scenarios that modify or delete records.
4. Verify test data before and after execution.
5. Avoid using production or personal data.
6. Clean up test data when necessary and when supported by the application.
7. Avoid hardcoding sensitive credentials or authentication tokens in automation scripts.
8. Use reusable test data where appropriate.
9. Ensure test scenarios do not unintentionally interfere with each other.
10. Use separate accounts when testing task ownership and access control.

---

## 7. Entry Criteria

Testing activities can begin when the following conditions are met:

1. The application is accessible.
2. The required test environment is available.
3. A suitable application access method is available.
4. Valid test account credentials are available when required.
5. The main application functionalities have been identified.
6. Initial Application Analysis is available.
7. Initial business rules have been documented.
8. Required automation tools and dependencies are configured before automation execution.
9. The automation project structure is ready before script implementation.
10. API documentation and required endpoints are accessible.
11. Required API authentication information is available.

---

## 8. Exit Criteria

Testing can be considered complete for a planned execution cycle when:

1. All planned test cases have been executed or their execution status has been documented.
2. Critical and high-priority test cases have passed or have documented results.
3. All identified bugs have been reported.
4. Critical and high-priority bugs have been resolved or formally documented as accepted risks.
5. Failed test cases have been investigated.
6. Regression testing has been completed for affected functionalities.
7. UI and API test execution results have been documented.
8. API responses have been validated against documented requirements.
9. Automation execution results have been reviewed.
10. Allure reports have been generated for automation execution.
11. Remaining limitations and known issues have been documented.

---

## 9. Test Deliverables

The following deliverables will be maintained throughout the project:

| Deliverable | Description |
|---|---|
| Application Analysis | Analysis of application features, users, and business rules. |
| Test Plan | Defines the testing scope, strategy, environment, and activities. |
| Test Scenarios | High-level descriptions of what needs to be tested. |
| Test Cases | Detailed test steps, test data, and expected results. |
| UI Automation Framework | Selenium automation framework using Java and TestNG. |
| API Automation Framework | REST Assured implementation for API testing. |
| UI Automation Scripts | Automated UI test scripts for selected scenarios. |
| API Automation Scripts | Automated API test scripts for selected endpoints. |
| Bug Reports | Documentation of identified application bugs. |
| Test Execution Results | Results of manual, UI automation, and API test execution. |
| Allure Reports | Automation execution reports. |
| GitHub Repository | Source code and project documentation. |

---

## 10. Defect Management

Any unexpected behavior identified during testing will be documented and tracked.

Each bug report should include:

- Bug Title.
- Description.
- Steps to Reproduce.
- Expected Result.
- Actual Result.
- Environment.
- Test Data.
- Attachments, when applicable.
- Severity.
- Priority.

For API-related bugs, the report should also include:

- HTTP Method.
- API Endpoint.
- Request Headers, when relevant.
- Request Payload, when relevant.
- Actual Response.
- Expected Response.
- HTTP Status Code.

Bugs will be reviewed and retested after fixes.

A bug will be closed when the actual behavior matches the expected behavior.

If a previously fixed bug occurs again, it will be reopened.

---

## 11. Risks and Mitigation

| Risk | Impact | Mitigation |
|---|---|---|
| Application downtime | Testing and execution may be blocked. | Retry testing when the application becomes available. |
| Invalid or unavailable demo credentials | Authentication testing may be blocked. | Confirm credentials or create a dedicated test account. |
| Unclear business rules | Expected results may be inaccurate. | Explore the application and confirm behavior before finalizing test cases. |
| Temporary board limitations | Some workflows may not be available or persistent. | Investigate temporary board behavior and document its limitations. |
| Dynamic test data | Automation scripts may become unreliable. | Use controlled and independent test data. |
| UI changes | Existing locators may stop working. | Use maintainable locators and update affected page objects. |
| API changes | Existing API tests may fail. | Review API documentation and update affected tests. |
| Authentication token expiration | Protected API tests may fail. | Handle token generation and reuse through API utilities. |
| Unstable application behavior | Test results may be inconsistent. | Investigate failures and distinguish application bugs from automation problems. |
| Task limit reached | Task creation scenarios may be blocked. | Prepare controlled test data and clean up tasks when supported. |
| API environment unavailability | API execution may be blocked. | Check API availability before execution. |

---

## 12. Assumptions and Dependencies

### 12.1 Assumptions

1. The application will remain available during testing activities.
2. The application will provide access to its main authentication and task management functionalities.
3. Test accounts can be created or provided.
4. The available API documentation will be used as a reference.
5. Application behavior will be explored before undocumented behavior is treated as an expected result.
6. Google Chrome will be used for all browser-based automation activities.
7. The documented API endpoints will be accessible for API testing.
8. API requests can be executed using valid authentication credentials where required.
9. Documented business rules will be used as initial references and checked against actual application behavior.

### 12.2 Dependencies

1. Availability of the hosted application.
2. Availability of valid test credentials or a supported registration method.
3. Availability of application and API documentation.
4. Stable internet connection.
5. Successful configuration of the automation environment.
6. Availability of the required Java and Maven dependencies.
7. Availability of Google Chrome.
8. Availability of the REST API environment.
9. Availability of a suitable method for managing test data.

---

## 13. Test Execution and Reporting

Test execution will be performed in the following sequence:

1. Review the Application Analysis and documented business rules.
2. Explore the application and confirm its main workflows.
3. Review the available API documentation.
4. Identify unclear requirements and record open questions.
5. Prepare test scenarios.
6. Prepare detailed UI and API test cases.
7. Execute manual testing for the planned scenarios.
8. Execute manual API tests where required.
9. Report and track identified bugs.
10. Identify stable scenarios suitable for automation.
11. Implement UI automation scripts using Selenium and TestNG.
12. Implement API automation scripts using REST Assured and TestNG.
13. Execute UI automated tests using Google Chrome.
14. Execute automated API tests independently of the browser.
15. Review execution results and investigate failures.
16. Generate Allure reports.
17. Perform regression testing when required.

### 13.1 Execution Reporting

The following information will be reviewed after each execution:

- Total test cases.
- Passed test cases.
- Failed test cases.
- Skipped test cases.
- UI automation execution results.
- API automation execution results.
- API response validation results.
- Execution status.
- Identified bugs.
- Known issues and limitations.
- Allure report.

---

## 14. Test Plan Approval

This document represents the initial testing strategy for the UPEX Obi Wan Kanban Task Management application.

The scope and testing activities may be updated as additional application behavior and business rules are confirmed.

The Test Plan will be reviewed and finalized before detailed test case preparation and automation implementation.

**Next Step:** Review and confirm the Application Analysis and Test Plan, then prepare Test Scenarios based on the documented requirements and business rules.