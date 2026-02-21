_QA Automation Framework – SauceDemo_

**Overview:**
This project implements a scalable BDD automation framework to test: 
https://www.saucedemo.com/

**The framework is built using:**

Selenium WebDriver,Java,Cucumber (BDD),TestNG,Maven,JSON-based test data,Config-driven environment setup

**This solution demonstrates:**

Automation framework design, Robust locator strategy, Test stability practices, Test data management, Database integration design, Clean separation of concerns, CI-ready execution

**Walkthrough Video**

https://drive.google.com/file/d/1N0MjdllQtO90XhMcvBIhbx9ZkixQDXyA/view?usp=sharing

**Setup & Execution**

1. Install Dependencies: import this project and mvn clean install

2. Run Tests: run TestRunner.java from IDE. Add tags @regression or @negativeScenario as per need.

**Configuration**

File: src/test/java/config/testConfig.properties

How to Change Browser: browser=chrome (Currently Chrome supported; extensible for other browsers.)

How to Enable Headless Mode: headless=true

---

**Engineering Notes:**

_**Why did you choose this framework structure?**_

1. I used a Page Object Model (POM) with clear separation of concerns:

2. Feature files contain only business logic.

3. Step definitions contain behavior mapping only.

4. Page classes contain locators and UI actions.

5. Utilities handle cross-cutting concerns (DriverFactory, WaitUtil, DBUtil, ConfigReader).

6. This structure improves readability, maintainability, and scalability while keeping locators centralized and reusable.

**_How does your wait strategy prevent flakiness?_**

Explicit waits are centralized in WaitUtil.
I wait for element visibility and clickability before interaction instead of using hard sleeps.

This:

1. Prevents race conditions

2. Synchronizes test execution with DOM readiness

3. Reduces timing-related failures

4. No hard waits are used in UI automation flow.

**_How does your locator strategy improve stability?_**

The primary strategy uses stable ID attributes with dynamic construction:

add-to-cart-<product-name>

This approach:

1. Avoids index-based locators

2. Avoids brittle XPath chains

3. Is independent of DOM hierarchy

4. Scales for multiple products dynamically

5. Fallback XPath strategy is provided but intentionally not preferred.

_**How would you scale this to 50+ scenarios?**_

1. Reusable page methods

2. Externalized JSON test data

3. Tag-based execution (@smoke, @regression)

4. Modular utility classes

5. Headless support for faster CI execution

6. Easily extendable POM structure

7. Parallel execution can be enabled using ThreadLocal driver management.

**_How would you execute this in CI/CD?_**

The framework is Maven-based and can be executed using: mvn clean test. In CI (e.g., GitHub Actions, Jenkins):

1. Checkout repository

2. Install dependencies

3. Run tests

4. Publish HTML report

5. Headless execution is controlled via configuration.

**_Two improvements with more time_**

1. Implement ThreadLocal driver for safe parallel execution.

2. Integrate advanced reporting (Extent Reports with detailed dashboard and logs).

------
**AI / Copilot Usage Disclosure:**

AI tools were used to assist with initial boilerplate structure, utility class templates, and documentation refinement.

All architectural decisions, driver lifecycle management, locator strategy implementation, wait strategy design, and debugging were manually implemented and validated.

Key improvements such as fixing duplicate driver sessions, correcting hook lifecycle issues, and refining dynamic locators were identified and resolved through hands-on debugging.

I am fully able to:

1. Modify locators live

2. Add new assertions

3. Extend scenarios

4. Explain wait strategy and driver lifecycle

The framework reflects my understanding of automation architecture and stability practices.

---
**Database Testing with Automation:**

SauceDemo does not provide direct database access. Therefore, the database integration included in this framework is a design demonstration to showcase how UI-to-database validation would be implemented in a real-world system.

The DB utility is fully config-driven and supports connection management, query execution, error handling, and clean teardown.

The validation flow, isolation strategy, cleanup strategy, and retry logic are documented to demonstrate how UI actions (e.g., order placement) would be verified against backend records in an enterprise application.

This approach reflects practical automation design for end-to-end validation in production environments.

---
**_Locator Strategy for Adding “Sauce Labs Backpack”_**
1. Robust Strategy (Implemented)

The preferred approach uses the stable id pattern provided by the application:

add-to-cart-<product-name>

Implementation:

String formattedName = productName.toLowerCase().replace(" ", "-");
By addButton = By.id("add-to-cart-" + formattedName);

Example:
"Sauce Labs Backpack" => add-to-cart-sauce-labs-backpack

Why this is robust:

Uses stable and unique ID

Not index-based

Not dependent on DOM hierarchy

Scales dynamically for multiple products

This strategy is implemented in working code inside ProductPage.addProductToCart().

2. Fallback Strategy (Less Ideal)

By.xpath("//div[text()='Sauce Labs Backpack']/ancestor::div[@class='inventory_item']//button")

Less ideal because:

Depends on DOM structure

More brittle to layout changes

Index-based locators and overly complex XPath chains were intentionally avoided to ensure stability.

---


