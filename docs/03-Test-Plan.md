# Test Plan – nopCommerce E-Commerce Application

**Document ID:** TP-001  
**Version:** 1.0  
**Status:** Draft  
**Project:** nopCommerce Automation Framework  
**Application:** nopCommerce Demo Store  
**Application URL:** https://demo.nopcommerce.com/  
**Prepared By:** QA Engineer  
**Date:** December 2026

---

## 1. Test Objectives

The main objectives of this testing project are:

- Verify that the main e-commerce functionalities work as expected.
- Identify and document functional bugs.
- Validate input fields and business rules.
- Cover positive and negative test scenarios.
- Perform regression testing.
- Build a maintainable and scalable automation framework.
- Evaluate the application through manual and automated testing.

## 2. Test Scope

### 2.1 In Scope

| Module | Testing Scope |
|---|---|
| Registration | Account creation and input validation |
| Login | Login and logout functionality |
| Home | Homepage and navigation |
| Search | Product search functionality |
| Categories | Product category navigation |
| Product Details | Product information and options |
| Shopping Cart | Add, update, and remove products |
| Wishlist | Add and remove products |
| Compare Products | Product comparison functionality |
| Checkout | Checkout workflow |
| My Account | Account information management |
| Orders | Order history |

### 2.2 Out of Scope

- Real payment transactions.
- Performance and load testing.
- Advanced security testing.
- Admin panel testing.
- Cross-browser testing.
- Testing functionalities unavailable in the demo environment.

## 3. Test Strategy

The project will follow a combination of manual and automated testing approaches.

| Testing Type | Approach |
|---|---|
| Exploratory Testing | Explore application behavior |
| Functional Testing | Validate application functionality |
| Positive Testing | Test valid inputs and workflows |
| Negative Testing | Test invalid inputs and conditions |
| Boundary Value Analysis | Test input boundaries |
| Regression Testing | Ensure existing functionality remains stable |
| UI Automation | Automate selected scenarios using Selenium |

### 3.1 Automation Strategy

The automation framework will use the following technologies:

| Technology | Purpose |
|---|---|
| Java | Programming Language |
| Selenium WebDriver 4 | Web UI Automation |
| TestNG | Test Execution and Management |
| Maven | Dependency and Build Management |
| Page Object Model | Framework Design Pattern |
| Allure Reports | Test Reporting |
| Git | Version Control |
| GitHub | Source Code Repository |
| GitHub Actions | Continuous Integration |

**Browser Strategy:** Google Chrome only.

Automation will focus on stable, repeatable, and high-priority test cases.

## 4. Test Environment

| Component | Configuration |
|---|---|
| Application | nopCommerce Demo Store |
| Environment | Public Demo |
| Operating System | Windows |
| Browser | Google Chrome |
| Programming Language | Java |
| Automation Tool | Selenium WebDriver 4 |
| Test Framework | TestNG |
| Build Tool | Maven |
| Reporting Tool | Allure |
| Version Control | Git and GitHub |

**Application URL:** https://demo.nopcommerce.com/

## 5. Entry Criteria

Testing can start when:

- The application is accessible.
- The testing scope is identified.
- Requirements are available or unclear requirements are documented.
- Test scenarios and test cases are prepared.
- Suitable test data is available.
- The testing environment is ready.

## 6. Exit Criteria

Testing can be considered complete when:

- All approved test cases have been executed or their execution status documented.
- Test results are recorded.
- Identified bugs are documented.
- Fixed bugs are retested when fixes become available.
- Remaining open bugs and risks are documented.
- A Test Execution Summary is prepared.

The presence of open bugs does not automatically prevent test completion; their impact must be documented.

## 7. Risks and Mitigation

| Risk | Impact | Mitigation |
|---|---|---|
| Shared Demo Environment | Test data may change | Use independent test data |
| Periodic Demo Reset | Test data may be lost | Recreate test data when needed |
| Unclear Requirements | Incorrect expected results | Document open questions |
| Dynamic Web Elements | Unstable automation | Use reliable locators and explicit waits |
| Application Downtime | Testing interruption | Record downtime and resume when available |
| Test Data Conflicts | Inconsistent results | Use unique test data where possible |

## 8. Test Deliverables

| Deliverable | Description |
|---|---|
| Project Overview | Application understanding |
| Requirements Analysis | Functional requirements and business rules |
| Test Plan | Testing strategy and scope |
| Test Scenarios | High-level test coverage |
| Test Cases | Detailed test procedures |
| Bug Reports | Documented application bugs |
| Automation Framework | Selenium automation source code |
| Allure Reports | Automation execution reports |
| README | Project documentation and setup instructions |

## 9. Assumptions and Constraints

- The public nopCommerce demo is used as the testing environment.
- The demo environment may be shared with other users.
- Demo data may be reset periodically.
- The demo storefront and admin demo are treated as separate environments.
- Business rules not confirmed by available requirements or application evidence will be documented as open questions.
- No real payment information or sensitive personal information will be used.
- Testing will be performed using Google Chrome only.

## 10. Test Execution and Defect Management

Test execution results will be recorded using the following statuses:

| Status | Description |
|---|---|
| Pass | Actual result matches expected result |
| Fail | Actual result differs from expected result |
| Blocked | Test execution cannot continue |
| Not Run | Test has not been executed |

Discovered bugs will be documented with:

- Bug Title
- Description
- Steps to Reproduce
- Expected Result
- Actual Result
- Severity
- Priority
- Environment
- Supporting Evidence

---

**Document Status:** Draft – Pending Review