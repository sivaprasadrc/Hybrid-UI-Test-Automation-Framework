## Overview

ATLAS is a Java-based UI test automation framework built using Selenium, Cucumber, and TestNG. It follows the Behaviour-Driven Development (BDD) approach and Page Object Model (POM) design pattern to create maintainable and reusable automated test workflows.

The framework incorporates Excel-based test data management, environment-specific configuration, dependency injection using PicoContainer, screenshot capture, Extent Reports integration, and automated failed-scenario reruns.

## Key Features

- **BDD Testing:** Cucumber and Gherkin-based test scenarios.
- **Browser Automation:** Selenium WebDriver.
- **Test Execution:** TestNG and Cucumber integration.
- **Design Pattern:** Page Object Model (POM).
- **Dependency Injection:** PicoContainer for scenario-level context sharing.
- **Test Data Management:** Excel-based data handling using Apache POI.
- **Environment Configuration:** Externalized environment properties.
- **Reporting:** Extent Reports integration.
- **Failure Analysis:** Screenshot capture and failed-scenario rerun support.
- **Reusable Components:** Centralized page objects, managers, services, and utilities.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 11 | Programming language |
| Selenium 4 | Browser automation |
| Cucumber 7 | BDD and Gherkin |
| TestNG | Test execution |
| Maven | Dependency and build management |
| Apache POI | Excel operations |
| Extent Reports | Test reporting |
| PicoContainer | Dependency injection |
| WebDriverManager | Browser driver management |

## Project Structure

- `context` – Test execution context and shared state.
- `cucumberOptions` – Test runner configurations.
- `enums` – Centralized constants and template definitions.
- `envConfig` – Environment-specific configuration.
- `hooks` – Test lifecycle management.
- `managers` – Page object and utility management.
- `pageObjects` – UI page interactions and reusable components.
- `services` – Reporting and screenshot services.
- `stepDefinition` – Cucumber step implementations.
- `testData` – Test data context.
- `utils` – Common utilities and Excel operations.
- `features` – Gherkin feature files.

## Design Approach

ATLAS emphasizes reusable components, separation of concerns, centralized configuration, and maintainable test automation architecture.
