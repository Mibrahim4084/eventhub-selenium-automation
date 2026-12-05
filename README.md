# EventHub — Selenium Test Automation Framework

End-to-end UI test automation framework built for the **EventHub** event booking web application using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven**. Designed with the **Page Object Model (POM)** pattern for maintainability, **Apache POI** for data-driven testing, and **ExtentReports** for HTML test reporting.

## Tech Stack
- **Language:** Java
- **Automation Tool:** Selenium WebDriver
- **Test Framework:** TestNG
- **Build & Dependency Management:** Maven
- **Design Pattern:** Page Object Model (POM)
- **Data-Driven Testing:** Apache POI (Excel)
- **Reporting:** ExtentReports
- **IDE & Version Control:** Eclipse IDE, Git, GitHub

## Test Coverage (26 Automated Tests)
- **Authentication:** Login with valid and invalid credentials (data-driven with multiple datasets via Excel) and Logout
- **Navigation & Redirects:** Header navigation and page redirect assertions
- **Event Discovery:** Search, category/criteria filtering, and sorting with result validation
- **Booking Flow:** End-to-end event booking, viewing **My Bookings**, and clearing bookings
- **Admin Module:** Adding new events from the admin panel

## Framework Structure
```text
eventhub-selenium-automation/
├── src/
│   ├── main/java/
│   │   ├── base/          # WebDriver setup, browser config, teardown
│   │   ├── pages/         # Page Object classes (locators & page actions)
│   │   └── utils/         # Excel reader (Apache POI) & ExtentReports config
│   └── test/java/
│       └── tests/         # TestNG test classes & assertions
├── test-data/             # Excel sheets for data-driven login tests
├── Reports/               # Generated ExtentReports HTML execution reports
├── testng.xml             # TestNG suite configuration
└── pom.xml                # Maven dependencies and plugins
