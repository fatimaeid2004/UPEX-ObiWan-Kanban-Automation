# Application Analysis – UPEX Obi Wan Kanban Task Management

| Document Information | Details |
|---|---|
| Document ID | AA-001 |
| Version | 1.1 |
| Status | Draft |
| Project Name | UPEX-ObiWan-Kanban-Automation |
| Application Name | UPEX Obi Wan |
| Application URL | https://obiwan.upexgalaxy.com/ |
| API Documentation | https://obiwan.upexgalaxy.com/api/docs |

---

## 1. Application Overview

UPEX Obi Wan is a web-based QA practice application that provides interactive exercises for practicing software testing concepts and a private Kanban task management board for end-to-end testing practice.

The application consists of two main areas:

1. **Academy Practice Components:** Provides interactive exercises covering different UI components and testing scenarios.
2. **Private Padawan Kanban Board:** Provides a task management environment that allows users to practice end-to-end testing and automation.

The main focus of this QA Automation project is the Private Padawan Kanban Board and its related REST API functionality.

The purpose of this project is to analyze the application's functionality, identify its business rules, understand its requirements, and establish the foundation for manual and automated testing.

### 1.1 Main Application Areas

| Area | Description |
|---|---|
| Academy Practice Components | Provides interactive exercises for practicing different UI components. |
| Private Padawan Kanban Board | Provides a private Kanban environment for managing tasks and practicing end-to-end testing. |

### 1.2 Project Testing Scope

The project focuses on the following functionalities:

- User Registration.
- User Login and Authentication.
- Kanban Dashboard.
- Task Creation.
- Task Retrieval.
- Task Updating.
- Task Deletion.
- Task Status Management.
- Drag-and-Drop Task Movement.
- Task Data Validation.
- REST API Testing.
- UI and API Integration Testing.

The Academy Practice Components are not included in the current automation scope.

### 1.3 Application Access

- Application URL: https://obiwan.upexgalaxy.com/
- Login URL: https://obiwan.upexgalaxy.com/login
- API Documentation: https://obiwan.upexgalaxy.com/api/docs

### 1.4 Authentication Options

The application provides two ways to access the Kanban practice environment:

**Temporary Private Board**

- Allows users to access a private practice board without creating a permanent account.
- Provides an isolated environment for testing.
- Access to the temporary board ends when the user logs out.

**Registered Account**

- Allows users to create an account through the registration process.
- Allows users to log in using their registered credentials.
- Provides access to their Kanban board.

**Demo Credentials (Not Yet Verified):**

- Email: `testuser@upex.dev`
- Password: `Test123!`

These credentials must be tested before being used in the automation framework.

---

## 2. Application Structure

The Kanban application contains the following main areas:

| Area | Description |
|---|---|
| Registration | Allows new users to create an account. |
| Login | Allows existing users to authenticate. |
| Dashboard | Main interface displayed after accessing the Kanban environment. |
| Kanban Board | Displays tasks organized according to their statuses. |
| Task Management | Provides operations for creating, viewing, updating, and deleting tasks. |
| API Documentation | Describes the available REST API endpoints and their expected behavior. |

### 2.1 Application Architecture

The application uses a frontend, backend API, and database architecture.

| Component | Technology / Description |
|---|---|
| Frontend | Next.js |
| Authentication | Auth.js and JWT |
| Backend | REST API |
| Database | PostgreSQL hosted on Neon |
| API Documentation | OpenAPI documentation |

The frontend communicates with the backend through REST API requests. The backend handles application operations, authentication, and communication with the database.

---

## 3. Functional Modules

### 3.1 Authentication Module

This module manages user registration, login, and authentication.

**Main Functionalities:**

- Register a new user.
- Log in using existing credentials.
- Retrieve the authenticated user's information.
- Handle authentication responses.
- Access protected application functionality.

**Registration Validation Rules:**

| Attribute | Rule |
|---|---|
| Name | Required, minimum 2 characters. |
| Email | Required. |
| Password | Required, minimum 6 characters. |

Additional email validation and uniqueness behavior should be confirmed through application testing.

**Related API Endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register a new user. |
| POST | `/api/auth/login` | Authenticate an existing user. |
| GET | `/api/auth/me` | Retrieve the current authenticated user's information. |

### 3.2 Kanban Dashboard Module

The dashboard is the main interface users access after entering the Kanban environment.

**Main Functionalities:**

- Display the Kanban board.
- Display tasks organized by status.
- Display task information.
- Move tasks between status columns using drag and drop.
- Organize tasks according to their current workflow status.

**Available Task Statuses:**

| Status Value | Description |
|---|---|
| `backlog` | Tasks that have not started. |
| `in_progress` | Tasks currently being worked on. |
| `done` | Completed tasks. |

**Details Requiring Verification:**

- Whether task movement is automatically saved.
- Whether task order is maintained after refreshing the page.
- Whether the board supports filtering or searching.
- Whether additional dashboard actions are available.
- Whether keyboard-based task movement is supported.

### 3.3 Task Management Module

This module handles task-related operations.

**Main Functionalities:**

- Create a new task.
- Retrieve existing tasks.
- View task details.
- Update task information.
- Delete a task.
- Change task status.
- Maintain task ordering.

**Related API Endpoints:**

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Retrieve tasks. |
| POST | `/api/tasks` | Create a new task. |
| GET | `/api/tasks/:id` | Retrieve a specific task. |
| PUT | `/api/tasks/:id` | Update an existing task. |
| DELETE | `/api/tasks/:id` | Delete a task. |
| PATCH | `/api/tasks/:id/status` | Update task status. |

**Task Data Attributes:**

| Attribute | Description | Validation / Details |
|---|---|---|
| id | Unique task identifier. | Identifies a specific task. |
| title | Task title. | Required, 1–200 characters. |
| description | Task description. | Optional, maximum 2000 characters. |
| status | Current task status. | `backlog`, `in_progress`, or `done`. |
| priority | Task priority. | `low`, `medium`, or `high`. |
| position | Task ordering information. | Used to maintain task order. |
| userId | Identifier of the task owner. | Associates the task with its user. |

**Task Priority Values:**

| Priority | Description |
|---|---|
| `low` | Low priority. |
| `medium` | Medium priority. |
| `high` | High priority. |

**Task Limit:**

- Each account can create a maximum of 30 tasks.

Additional task validation and ownership behavior must be verified through application exploration and API testing.

### 3.4 API Documentation Module

The application provides REST API documentation describing the available endpoints and their expected requests and responses.

**Main Purposes:**

- Understand available API operations.
- Identify required request parameters.
- Review request payload structures.
- Understand response formats and status codes.
- Identify authentication requirements.
- Support manual API testing.
- Support future API automation using REST Assured.

### 3.5 Authentication and Authorization

The application uses JWT-based authentication.

**Main Characteristics:**

- Successful login provides an authentication token.
- Protected API operations require authentication.
- The token is sent through the Authorization header.
- The documented token expiration period is 24 hours.

Example Authorization Header:

`Authorization: Bearer <access_token>`

Authentication and authorization behavior will be included in API testing.

---

## 4. User Types

Based on the identified application access options, the following user types are considered:

| User Type | Description |
|---|---|
| Unauthenticated Visitor | A user who has not authenticated and may access public or authentication-related functionality. |
| Temporary Private Board User | A user accessing an isolated temporary Kanban environment. |
| Registered User | A user who has created an account and can log in to access their Kanban environment. |

No additional administrative roles or permission levels are assumed until they are confirmed.

---

## 5. Business Rules

The following business rules represent the currently documented application behavior.

Rules requiring additional confirmation are marked as To Be Verified.

| ID | Business Rule | Status |
|---|---|---|
| BR-01 | A user must provide an email and password to log in. | Documented |
| BR-02 | A user must register before logging in if they do not already have an account. | Documented |
| BR-03 | Registration requires a name, email, and password. | Documented |
| BR-04 | The registered user's name must contain at least 2 characters. | Documented |
| BR-05 | The password must contain at least 6 characters. | Documented |
| BR-06 | The application must reject invalid login credentials. | Documented |
| BR-07 | Authenticated users can access protected task management functionality. | Documented |
| BR-08 | Task-related API operations require authentication. | Documented |
| BR-09 | Each task must have a title. | Documented |
| BR-10 | A task title must contain between 1 and 200 characters. | Documented |
| BR-11 | A task description is optional and cannot exceed 2000 characters. | Documented |
| BR-12 | Each task has a status representing its current Kanban workflow position. | Documented |
| BR-13 | Supported task statuses are `backlog`, `in_progress`, and `done`. | Documented |
| BR-14 | Each task has a priority value. | Documented |
| BR-15 | Supported task priorities are `low`, `medium`, and `high`. | Documented |
| BR-16 | Users can create new tasks. | Documented |
| BR-17 | Users can retrieve existing tasks. | Documented |
| BR-18 | Users can update existing task information. | Documented |
| BR-19 | Users can delete existing tasks. | Documented |
| BR-20 | Users can change a task's status. | Documented |
| BR-21 | Each account can create a maximum of 30 tasks. | Documented |
| BR-22 | The authentication token expires after 24 hours. | Documented |
| BR-23 | Moving a task between Kanban columns should update its status. | To Be Verified |
| BR-24 | Task ordering should be maintained after task movement or page refresh. | To Be Verified |
| BR-25 | Users should only access tasks they are authorized to manage. | To Be Verified |
| BR-26 | The application should prevent duplicate registration using an existing email address. | To Be Verified |

---

## 6. Feature Priorities

The following priorities are proposed for the initial testing scope.

| Feature | Priority | Reason |
|---|---|---|
| User Registration | High | Required for creating user accounts. |
| User Login | High | Required to access protected functionality. |
| Authentication and Authorization | High | Protects access to user accounts and task data. |
| Kanban Dashboard | High | Main application interface. |
| Create Task | High | Core task management functionality. |
| Update Task | High | Core task management functionality. |
| Change Task Status | High | Essential Kanban functionality. |
| Delete Task | High | Core task management functionality. |
| Retrieve Tasks | High | Required to display existing tasks. |
| Task Data Validation | High | Ensures task information follows application rules. |
| Task Data Isolation | High | Important for protecting user data. |
| API Documentation | Medium | Supports API understanding and testing. |

---

## 7. Application Constraints and Limitations

The following points may affect testing and automation:

1. The application is accessed through a hosted web environment.
2. Authentication is required before accessing protected task management functionality.
3. API task operations may require a valid JWT token.
4. JWT tokens expire after 24 hours.
5. Each account has a maximum task limit of 30.
6. Temporary private board access ends when the user logs out.
7. Test accounts and test data must be managed carefully to avoid reaching application limits.
8. The database is hosted on Neon PostgreSQL.
9. Direct database access is not included in the current testing scope.
10. The application behavior must be confirmed before finalizing automation scenarios.
11. The current UI automation scope targets Google Chrome only.
12. The Academy Practice Components are excluded from the current Kanban automation scope.

---

## 8. Automation Candidates

The following functionalities are potential candidates for UI and API automation.

### 8.1 UI Automation Candidates

| Module | Automation Candidate |
|---|---|
| Registration | Successful registration. |
| Registration | Registration validation scenarios. |
| Login | Successful login. |
| Login | Invalid credentials scenarios. |
| Dashboard | Verify dashboard accessibility after authentication. |
| Task Management | Create a new task. |
| Task Management | Update an existing task. |
| Task Management | Delete a task. |
| Task Management | Verify task information. |
| Kanban Board | Move tasks between status columns. |
| Kanban Board | Verify task status after movement. |
| Kanban Board | Verify task ordering after movement. |

### 8.2 API Automation Candidates

- Register a new user.
- Log in using valid credentials.
- Validate invalid login requests.
- Retrieve authenticated user information.
- Create a task.
- Retrieve all tasks.
- Retrieve a specific task by ID.
- Update an existing task.
- Delete a task.
- Update task status.
- Validate task input rules.
- Validate authentication requirements.
- Validate task ownership and data isolation.
- Validate the maximum task limit.

### 8.3 Automation Framework Considerations

The automation framework will use the following tools and practices:

| Tool / Practice | Purpose |
|---|---|
| Java | Programming language. |
| Maven | Dependency and build management. |
| Selenium WebDriver | UI automation. |
| TestNG | Test execution and organization. |
| REST Assured | API automation. |
| Allure | Test reporting. |
| Page Object Model (POM) | Organizing UI page classes and reusable actions. |
| Reusable API Specifications | Organizing API requests and common configurations. |
| Test Data Management | Managing test accounts and task data. |

The application provides documented `data-testid` selectors that can be evaluated and used to create stable UI locators.

---

## 9. Open Questions

The following questions require additional investigation before finalizing all requirements and test scenarios.

| ID | Question | Status |
|---|---|---|
| OQ-01 | Are the provided demo credentials still valid? | Open |
| OQ-02 | What is the complete email validation behavior during registration? | Open |
| OQ-03 | Does the registration process reject an email address that already exists? | Open |
| OQ-04 | Are all documented registration validation rules enforced in the UI? | Open |
| OQ-05 | Does moving a task between columns automatically save its new status? | Open |
| OQ-06 | Is task ordering maintained after refreshing the page? | Open |
| OQ-07 | Does the application provide task filtering or searching? | Open |
| OQ-08 | Is there a confirmation message before deleting a task? | Open |
| OQ-09 | Can users access only their own tasks through the API? | Open |
| OQ-10 | What happens when a user attempts to create the 31st task? | Open |
| OQ-11 | Can a task be restored after deletion? | Open |
| OQ-12 | What happens when an expired JWT token is used? | Open |
| OQ-13 | Does logging out invalidate the authentication token immediately? | Open |
| OQ-14 | Are there additional roles or permissions within the application? | Open |
| OQ-15 | Does the temporary private board support all task management operations available to registered users? | Open |

---

## 10. References

The following resources are used as references for application analysis:

1. **Application:** https://obiwan.upexgalaxy.com/
2. **Login Page:** https://obiwan.upexgalaxy.com/login
3. **API Documentation:** https://obiwan.upexgalaxy.com/api/docs
4. **Official Application Repository:** https://github.com/upex-galaxy/upex-obi-wan
5. **QA Automation Project Repository:** https://github.com/fatimaeid2004/UPEX-ObiWan-Kanban-Automation

---

## 11. Document Status

This document represents the updated application analysis based on the available application information, API documentation, and QA practice documentation.

Documented business rules and application functionalities provide the foundation for defining test scenarios and test cases.

Any behavior that has not been confirmed through application exploration or testing remains marked as To Be Verified or Open.

The document will be updated as additional requirements and application behaviors are verified.

**Next Step:** Review the Test Plan and align its scope, testing strategy, and environment with the updated Application Analysis.