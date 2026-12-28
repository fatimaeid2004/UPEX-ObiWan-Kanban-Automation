# Test Scenarios – UPEX Obi Wan Kanban Task Management

| Document Information | Details |
|---|---|
| Document ID | TS-001 |
| Version | 1.0 |
| Status | Draft |
| Project Name | UPEX-ObiWan-Kanban-Automation |
| Application Name | UPEX Obi Wan |
| Application URL | https://obiwan.upexgalaxy.com/ |

---

## 1. Authentication

### 1.1 Registration

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| AUTH-REG-001 | Register a new account using valid information | Positive | High | To Be Verified |
| AUTH-REG-002 | Register an account with all required fields empty | Negative | High | To Be Verified |
| AUTH-REG-003 | Register an account without providing a name | Negative | High | To Be Verified |
| AUTH-REG-004 | Register an account without providing an email | Negative | High | To Be Verified |
| AUTH-REG-005 | Register an account without providing a password | Negative | High | To Be Verified |
| AUTH-REG-006 | Register an account with a name shorter than 2 characters | Boundary | Medium | Documented Rule – To Be Verified |
| AUTH-REG-007 | Register an account with a name containing exactly 2 characters | Boundary | Medium | Documented Rule – To Be Verified |
| AUTH-REG-008 | Register an account with a password shorter than 6 characters | Boundary | High | Documented Rule – To Be Verified |
| AUTH-REG-009 | Register an account with a password containing exactly 6 characters | Boundary | High | Documented Rule – To Be Verified |
| AUTH-REG-010 | Register an account using an invalid email format | Negative | High | To Be Verified |
| AUTH-REG-011 | Register an account using an email that already exists | Negative | High | To Be Verified |

### 1.2 Login and Session

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| AUTH-LOGIN-001 | Log in using valid registered credentials | Positive | High | To Be Verified |
| AUTH-LOGIN-002 | Log in using an incorrect password | Negative | High | To Be Verified |
| AUTH-LOGIN-003 | Log in using an email that is not registered | Negative | High | To Be Verified |
| AUTH-LOGIN-004 | Log in without providing an email | Negative | High | To Be Verified |
| AUTH-LOGIN-005 | Log in without providing a password | Negative | High | To Be Verified |
| AUTH-LOGIN-006 | Log in with both email and password empty | Negative | High | To Be Verified |
| AUTH-LOGIN-007 | Log in using an invalid email format | Negative | Medium | To Be Verified |
| AUTH-SESSION-001 | Access the authenticated user profile using a valid authentication token | API | High | To Be Verified |
| AUTH-SESSION-002 | Access the authenticated user profile without an authentication token | API | High | To Be Verified |
| AUTH-SESSION-003 | Access the authenticated user profile using an invalid token | API | High | To Be Verified |
| AUTH-SESSION-004 | Access the authenticated user profile using an expired token | API | High | Documented Rule – To Be Verified |
| AUTH-SESSION-005 | Verify authentication behavior after logging out, if logout is supported | Functional / API | Medium | Pending Feature Verification |

---

## 2. Temporary Access

### 2.1 Temporary Board Access

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| TEMP-001 | Create a temporary private board without registering an account | Positive | High | Documented – To Be Verified |
| TEMP-002 | Access the Kanban board after successfully creating temporary access | Positive | High | Documented – To Be Verified |
| TEMP-003 | Access a temporary board without using regular account login | Functional | High | Documented – To Be Verified |
| TEMP-004 | Verify that a temporary board is isolated from other users' boards | Security | High | Documented Rule – To Be Verified |
| TEMP-005 | Log out from a temporary board session | Functional | High | Documented – To Be Verified |
| TEMP-006 | Verify that access to the temporary board ends after logging out | Functional | High | Documented Rule – To Be Verified |

### 2.2 Temporary Access Open Questions

- Can a temporary board be restored after logging out?
- Does temporary board access have a time-based expiration?
- Can users convert a temporary board into a permanent account?
- What happens when the user refreshes the browser during a temporary session?

---

## 3. Kanban Board

### 3.1 Board Display

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| BOARD-001 | Display the Kanban board after successful authentication | Positive | High | To Be Verified |
| BOARD-002 | Display the Kanban board for a temporary user | Positive | High | To Be Verified |
| BOARD-003 | Load the Kanban board when the user has no tasks | Positive | High | To Be Verified |
| BOARD-004 | Refresh the page while viewing the Kanban board | Functional | Medium | To Be Verified |
| BOARD-005 | Verify that board data belongs to the authenticated user | Security | High | Documented Rule – To Be Verified |

### 3.2 Columns and Task Cards

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| BOARD-006 | Display the Backlog column | Positive | High | Documented Rule – To Be Verified |
| BOARD-007 | Display the In Progress column | Positive | High | Documented Rule – To Be Verified |
| BOARD-008 | Display the Done column | Positive | High | Documented Rule – To Be Verified |
| BOARD-009 | Display task titles on the Kanban board | Positive | High | To Be Verified |
| BOARD-010 | Display each task in its corresponding status column | Functional | High | Documented Rule – To Be Verified |
| BOARD-011 | Display task priority on the task card | Functional | Medium | To Be Verified |
| BOARD-012 | Display multiple task cards within the same column | Positive | High | To Be Verified |
| BOARD-013 | Display a column correctly when it contains no tasks | Positive | Medium | To Be Verified |
| BOARD-014 | Display tasks according to their stored position | Functional | High | Documented Rule – To Be Verified |
| BOARD-015 | Maintain task ordering after refreshing the board | Functional | High | To Be Verified |

### 3.3 Board Open Questions

- Are task counts displayed in each column?
- Does the board support pagination or infinite scrolling?
- Does the board automatically refresh after task updates?
- Is task ordering controlled through drag and drop?
- Is the board layout responsive across different screen sizes?
- What loading indicator appears while board data is being retrieved?
- What message appears when the board fails to load?

---

## 4. Task Management

### 4.1 Create Task

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| TASK-CREATE-001 | Create a task using valid information | Positive | High | To Be Verified |
| TASK-CREATE-002 | Create a task with only the required title | Positive | High | Documented Rule – To Be Verified |
| TASK-CREATE-003 | Create a task with a title containing 1 character | Boundary | High | Documented Rule – To Be Verified |
| TASK-CREATE-004 | Create a task with a title containing 200 characters | Boundary | High | Documented Rule – To Be Verified |
| TASK-CREATE-005 | Create a task with a title exceeding 200 characters | Boundary / Negative | High | Documented Rule – To Be Verified |
| TASK-CREATE-006 | Create a task without providing a title | Negative | High | Documented Rule – To Be Verified |
| TASK-CREATE-007 | Create a task with a description containing 2000 characters | Boundary | Medium | Documented Rule – To Be Verified |
| TASK-CREATE-008 | Create a task with a description exceeding 2000 characters | Boundary / Negative | Medium | Documented Rule – To Be Verified |
| TASK-CREATE-009 | Create a task using each supported priority value | Positive | High | Documented Rule – To Be Verified |
| TASK-CREATE-010 | Create a task using each supported status value | Positive | High | Documented Rule – To Be Verified |
| TASK-CREATE-011 | Create a task when the account already contains 30 tasks | Boundary | High | Documented Rule – To Be Verified |
| TASK-CREATE-012 | Attempt to create a 31st task for the same account | Negative | High | Documented Rule – To Be Verified |

### 4.2 Read Task

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| TASK-READ-001 | View the details of an existing task | Positive | High | To Be Verified |
| TASK-READ-002 | Verify that task details display the correct title, description, status, and priority | Functional | High | To Be Verified |
| TASK-READ-003 | Attempt to access a task that does not exist | Negative | High | To Be Verified |
| TASK-READ-004 | Attempt to access a task belonging to another user | Security | High | Documented Rule – To Be Verified |

### 4.3 Update Task

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| TASK-UPDATE-001 | Update an existing task using valid information | Positive | High | To Be Verified |
| TASK-UPDATE-002 | Update the task title | Positive | High | To Be Verified |
| TASK-UPDATE-003 | Update the task description | Positive | Medium | To Be Verified |
| TASK-UPDATE-004 | Update the task priority | Positive | High | Documented Rule – To Be Verified |
| TASK-UPDATE-005 | Update the task status | Functional | High | Documented Rule – To Be Verified |
| TASK-UPDATE-006 | Update the task title to an empty value | Negative | High | Documented Rule – To Be Verified |
| TASK-UPDATE-007 | Update the task title with more than 200 characters | Boundary / Negative | High | Documented Rule – To Be Verified |
| TASK-UPDATE-008 | Update the task description with more than 2000 characters | Boundary / Negative | Medium | Documented Rule – To Be Verified |
| TASK-UPDATE-009 | Update a task that does not exist | Negative | High | To Be Verified |
| TASK-UPDATE-010 | Attempt to update a task belonging to another user | Security | High | Documented Rule – To Be Verified |
| TASK-UPDATE-011 | Verify that updated task information is retained after refreshing the board | Functional | High | To Be Verified |

### 4.4 Delete Task

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| TASK-DELETE-001 | Delete an existing task | Positive | High | To Be Verified |
| TASK-DELETE-002 | Verify that a deleted task no longer appears on the board | Functional | High | To Be Verified |
| TASK-DELETE-003 | Verify that a deleted task can no longer be accessed | Functional | High | To Be Verified |
| TASK-DELETE-004 | Attempt to delete a task that does not exist | Negative | Medium | To Be Verified |
| TASK-DELETE-005 | Attempt to delete a task belonging to another user | Security | High | Documented Rule – To Be Verified |

### 4.5 Task Management Open Questions

- Does the application display a confirmation dialog before deleting a task?
- Can users cancel the deletion operation?
- Does the application display a success message after creating, updating, or deleting a task?
- Can users restore deleted tasks?
- Are task changes saved immediately?
- What happens to the task position when another task is deleted?

---

## 5. Task Status, Priority, and Position

### 5.1 Status Management

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| STATUS-001 | Update an existing task from Backlog to In Progress | Functional | High | Documented Rule – To Be Verified |
| STATUS-002 | Update an existing task from In Progress to Done | Functional | High | Documented Rule – To Be Verified |
| STATUS-003 | Update an existing task from Done to Backlog | Functional | Medium | Documented Rule – To Be Verified |
| STATUS-004 | Update an existing task between all supported statuses | Functional | High | Documented Rule – To Be Verified |
| STATUS-005 | Attempt to assign an unsupported status to a task | Negative | High | Documented Rule – To Be Verified |

### 5.2 Drag and Drop

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| STATUS-006 | Move a task from Backlog to In Progress using drag and drop | Functional | High | Pending Feature Verification |
| STATUS-007 | Move a task from In Progress to Done using drag and drop | Functional | High | Pending Feature Verification |
| STATUS-008 | Move a task from Done to Backlog using drag and drop | Functional | Medium | Pending Feature Verification |
| STATUS-009 | Move a task between columns and verify its updated status | Functional | High | Pending Feature Verification |
| STATUS-010 | Verify that task status remains updated after refreshing the board | Functional | High | Pending Feature Verification |
| STATUS-011 | Attempt to drop a task outside a valid column | Negative | Medium | Pending Feature Verification |

### 5.3 Priority Management

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| PRIORITY-001 | Update a task priority from Low to Medium | Functional | Medium | Documented Rule – To Be Verified |
| PRIORITY-002 | Update a task priority from Medium to High | Functional | High | Documented Rule – To Be Verified |
| PRIORITY-003 | Update a task priority between all supported values | Functional | High | Documented Rule – To Be Verified |
| PRIORITY-004 | Attempt to assign an unsupported priority value | Negative | High | Documented Rule – To Be Verified |
| PRIORITY-005 | Verify that the updated priority is retained after refreshing the board | Functional | High | To Be Verified |

### 5.4 Task Position and Ordering

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| POSITION-001 | Verify that a newly created task receives a valid position | Functional | Medium | Documented Rule – To Be Verified |
| POSITION-002 | Verify task ordering within the same column | Functional | High | Documented Rule – To Be Verified |
| POSITION-003 | Move a task to another column and verify its position | Functional | High | Documented Rule – To Be Verified |
| POSITION-004 | Verify task ordering after deleting a task from a column | Functional | Medium | To Be Verified |

### 5.5 Status, Priority, and Position Open Questions

- Does the board support drag and drop for changing task status?
- Does moving a task between columns automatically update its status?
- Can tasks move freely between all three statuses?
- Does the application allow reordering tasks within the same column?
- How is the position value calculated when a task is moved?
- Does the board update automatically after a status or priority change?
- Are there any restrictions on moving completed tasks back to previous statuses?

---

## 6. Validation, Security, and Data Integrity

### 6.1 Additional Input Validation

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| VALID-001 | Verify validation behavior when a task title contains only whitespace | Negative | Medium | Pending Rule Verification |
| VALID-002 | Verify validation behavior when a task title contains leading or trailing whitespace | Functional | Medium | Pending Rule Verification |
| VALID-003 | Verify that invalid input does not result in unintended data changes | Functional | High | To Be Verified |
| VALID-004 | Verify that optional task fields can be left empty | Positive | Medium | Documented Rule – To Be Verified |
| VALID-005 | Verify how the application handles special characters in task input | Functional | Medium | To Be Verified |
| VALID-006 | Verify how the application handles unexpected or malformed input | Negative | Medium | To Be Verified |

### 6.2 Data Integrity

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| DATA-001 | Verify that creating a task does not modify existing tasks | Data Integrity | High | To Be Verified |
| DATA-002 | Verify that updating a task does not unintentionally modify other tasks | Data Integrity | High | To Be Verified |
| DATA-003 | Verify that deleting a task does not delete other tasks | Data Integrity | High | To Be Verified |
| DATA-004 | Verify that task data remains consistent between the board and stored data | Data Integrity | High | To Be Verified |
| DATA-005 | Verify that task position remains consistent after task operations | Data Integrity | Medium | Documented Rule – To Be Verified |

### 6.3 Security and Data Isolation

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| SEC-001 | Prevent an unauthenticated user from accessing protected user data | Security / API | High | To Be Verified |
| SEC-002 | Prevent a user from accessing another user's task data | Security / API | High | Documented Rule – To Be Verified |
| SEC-003 | Prevent a user from modifying another user's tasks | Security / API | High | Documented Rule – To Be Verified |
| SEC-004 | Prevent a user from deleting another user's tasks | Security / API | High | Documented Rule – To Be Verified |
| SEC-005 | Verify that users cannot access another user's private board data | Security | High | Documented Rule – To Be Verified |

### 6.4 Validation and Security Open Questions

- Does the application trim leading and trailing whitespace?
- Are whitespace-only titles rejected?
- Are validation rules identical between the UI and API?
- Does the application validate input on the client side, server side, or both?
- What error response is returned when a business rule is violated?
- Does the application preserve previously entered data after validation errors?
- Are there additional restrictions on special characters?

---

## 7. API Testing

> API scenarios are planned separately from UI scenarios because they validate application behavior through API requests. Exact endpoint URLs, methods, and request/response structures must be taken from the available API documentation before implementing detailed API tests.

### 7.1 API Authentication

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-AUTH-001 | Register a new user using valid API request data | Positive | High | To Be Verified |
| API-AUTH-002 | Register a user with missing required data | Negative | High | Documented Rule – To Be Verified |
| API-AUTH-003 | Register a user using an existing email address | Negative | High | To Be Verified |
| API-AUTH-004 | Log in using valid credentials through the API | Positive | High | To Be Verified |
| API-AUTH-005 | Log in using an incorrect password through the API | Negative | High | To Be Verified |
| API-AUTH-006 | Send an authentication request with missing credentials | Negative | High | To Be Verified |
| API-AUTH-007 | Access a protected endpoint using a valid JWT token | Positive | High | Documented Rule – To Be Verified |
| API-AUTH-008 | Access a protected endpoint without an authentication token | Negative | High | To Be Verified |
| API-AUTH-009 | Access a protected endpoint using an invalid authentication token | Negative | High | To Be Verified |
| API-AUTH-010 | Access a protected endpoint using an expired authentication token | Negative | High | Documented Rule – To Be Verified |

### 7.2 User API Operations

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-USER-001 | Retrieve the authenticated user's profile using a valid token | Positive | High | To Be Verified |
| API-USER-002 | Retrieve the user profile without authentication | Negative | High | To Be Verified |
| API-USER-003 | Retrieve the user profile using an invalid token | Negative | High | To Be Verified |
| API-USER-004 | Verify that the returned user information belongs to the authenticated user | Security | High | Documented Rule – To Be Verified |

### 7.3 Task API – Create and Read

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-TASK-001 | Create a task using a valid API request | Positive | High | To Be Verified |
| API-TASK-002 | Create a task without providing a title | Negative | High | Documented Rule – To Be Verified |
| API-TASK-003 | Create a task with a title exceeding 200 characters | Boundary / Negative | High | Documented Rule – To Be Verified |
| API-TASK-004 | Create a task with a description exceeding 2000 characters | Boundary / Negative | Medium | Documented Rule – To Be Verified |
| API-TASK-005 | Create a task using an unsupported status value | Negative | High | Documented Rule – To Be Verified |
| API-TASK-006 | Create a task using an unsupported priority value | Negative | High | Documented Rule – To Be Verified |
| API-TASK-007 | Create a task without an authentication token | Negative | High | To Be Verified |
| API-TASK-008 | Retrieve the list of tasks belonging to the authenticated user | Positive | High | To Be Verified |
| API-TASK-009 | Retrieve a task using its valid unique identifier | Positive | High | To Be Verified |
| API-TASK-010 | Retrieve a task using a non-existing identifier | Negative | High | To Be Verified |
| API-TASK-011 | Retrieve a task belonging to another user | Security | High | Documented Rule – To Be Verified |

### 7.4 Task API – Update and Delete

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-TASK-012 | Update an existing task using valid request data | Positive | High | To Be Verified |
| API-TASK-013 | Update a task using an invalid identifier | Negative | High | To Be Verified |
| API-TASK-014 | Update a task with an unsupported status value | Negative | High | Documented Rule – To Be Verified |
| API-TASK-015 | Update a task with an unsupported priority value | Negative | High | Documented Rule – To Be Verified |
| API-TASK-016 | Update a task belonging to another user | Security | High | Documented Rule – To Be Verified |
| API-TASK-017 | Delete an existing task using its valid identifier | Positive | High | To Be Verified |
| API-TASK-018 | Delete a task using a non-existing identifier | Negative | Medium | To Be Verified |
| API-TASK-019 | Delete a task belonging to another user | Security | High | Documented Rule – To Be Verified |
| API-TASK-020 | Delete a task without an authentication token | Negative | High | To Be Verified |

### 7.5 API Request and Response Validation

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-RESPONSE-001 | Verify the HTTP status code returned for a successful request | Functional | High | To Be Verified |
| API-RESPONSE-002 | Verify the HTTP status code returned for an invalid request | Negative | High | To Be Verified |
| API-RESPONSE-003 | Verify the response content type | Functional | Medium | To Be Verified |
| API-RESPONSE-004 | Verify that the response contains the expected task properties | Functional | High | To Be Verified |
| API-RESPONSE-005 | Verify that the returned task ID is unique | Data Integrity | High | Documented Rule – To Be Verified |
| API-RESPONSE-006 | Verify that the returned task status matches the submitted status | Functional | High | To Be Verified |
| API-RESPONSE-007 | Verify that the returned task priority matches the submitted priority | Functional | High | To Be Verified |
| API-RESPONSE-008 | Verify that error responses provide appropriate error information | Functional | Medium | To Be Verified |
| API-RESPONSE-009 | Verify that task data remains consistent after creating, updating, and deleting tasks | Data Integrity | High | To Be Verified |

### 7.6 API Business Rule Enforcement

| Scenario ID | Test Scenario | Test Type | Priority | Status |
|---|---|---|---|---|
| API-RULE-001 | Prevent creating more than 30 tasks for the same account through the API | Business Rule | High | Documented Rule – To Be Verified |
| API-RULE-002 | Enforce the minimum and maximum task title length | Boundary | High | Documented Rule – To Be Verified |
| API-RULE-003 | Enforce the maximum task description length | Boundary | Medium | Documented Rule – To Be Verified |
| API-RULE-004 | Accept only supported task status values | Business Rule | High | Documented Rule – To Be Verified |
| API-RULE-005 | Accept only supported task priority values | Business Rule | High | Documented Rule – To Be Verified |
| API-RULE-006 | Ensure task ownership is enforced for task operations | Security | High | Documented Rule – To Be Verified |
| API-RULE-007 | Verify that task position is handled consistently during task operations | Data Integrity | Medium | Documented Rule – To Be Verified |

### 7.7 API Open Questions

- What are the exact API endpoint URLs?
- Which HTTP methods are supported by each endpoint?
- What are the expected HTTP status codes for successful and failed operations?
- What are the exact request and response structures?
- Does the API use PUT, PATCH, or both for updating tasks?
- What response is returned when a user attempts to access another user's task?
- How are invalid or expired JWT tokens handled?
- Are there API rate limits?
- Does the API support pagination when retrieving tasks?
- How are task positions updated through API operations?

---

## 8. Consolidated Business Rules

| Rule ID | Business Rule | Source / Status |
|---|---|---|
| BR-001 | Registration requires a name, email, and password. | Documented – To Be Verified |
| BR-002 | The name must contain at least 2 characters. | Documented – To Be Verified |
| BR-003 | The password must contain at least 6 characters. | Documented – To Be Verified |
| BR-004 | Login requires an email and password. | Documented – To Be Verified |
| BR-005 | Authentication uses JWT tokens. | Documented – To Be Verified |
| BR-006 | The JWT token has a documented expiration period of 24 hours. | Documented – To Be Verified |
| BR-007 | Users can create a temporary private board without registering a regular account. | Documented – To Be Verified |
| BR-008 | Temporary boards are isolated from other users' boards. | Documented – To Be Verified |
| BR-009 | Logging out terminates access to the temporary board. | Documented – To Be Verified |
| BR-010 | The Kanban board organizes tasks according to their status. | Documented – To Be Verified |
| BR-011 | Supported task statuses are backlog, in_progress, and done. | Documented – To Be Verified |
| BR-012 | Supported task priorities are low, medium, and high. | Documented – To Be Verified |
| BR-013 | Each task must have a title containing 1–200 characters. | Documented – To Be Verified |
| BR-014 | The task description is optional and must not exceed 2000 characters. | Documented – To Be Verified |
| BR-015 | Each account can contain a maximum of 30 tasks. | Documented – To Be Verified |
| BR-016 | Each task has a unique identifier. | Documented – To Be Verified |
| BR-017 | Each task is associated with a user ID. | Documented – To Be Verified |
| BR-018 | Each task has a position that determines its ordering. | Documented – To Be Verified |

---

## 9. Document Status and Notes

This document is currently in Draft status.

The test scenarios are based on the available application analysis and documented business rules. They define the planned testing scope for the application and will be used as the basis for preparing detailed test cases.

The following distinctions apply:

- **Documented – To Be Verified:** The rule or behavior is mentioned in the available documentation but has not been independently confirmed.
- **To Be Verified:** The scenario is planned, but its expected application behavior has not yet been established.
- **Pending Feature Verification:** The scenario depends on confirming whether the feature is supported.
- **Pending Rule Verification:** The scenario depends on clarifying a business rule that is not currently documented.

Exact API endpoints, HTTP methods, request/response structures, and expected status codes must be established from the API documentation before implementing API test cases.

No scenario status in this document should be interpreted as evidence that the application has been tested or that the behavior has been independently confirmed.