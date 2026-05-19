# SauceDemo E-Commerce Automation Framework 🚀

A robust, enterprise-grade test automation framework built using **Java** and **Selenium WebDriver** to validate the end-to-end user journeys of the [SauceDemo](https://www.saucedemo.com/) e-commerce platform. This project utilizes the **Page Object Model (POM)** architecture to ensure high maintainability, reusability, and scalability.

---

## 🛠️ Tech Stack & Key Tools

* **Programming Language:** Java (JDK 11+)
* **Automation Tool:** Selenium WebDriver (v4.x)
* **Test Runner:** TestNG
* **Design Pattern:** Page Object Model (POM) with Fluent/Chaining API style
* **Reporting Tool:** Allure Reports
* **Build Tool:** Maven
* **CI/CD Pipeline:** GitHub Actions
* **API Testing:** RestAssured (Integrated for backend data seeding/validation)
* **Data Generation:** Java Faker (For dynamic user credentials)

---

## 🏗️ Project Architecture & Features

This framework is structured to separate test logic from page-specific UI interactions, promoting clean code and parallel test execution capabilities.

* **Page Object Model (POM):** Every web page has a corresponding Page class defining its web elements and actions.
* **Fluent Page Chaining:** Methods return the next page object, allowing seamless end-to-end test flow writing (e.g., `loginPage.Load().login().AddToCartProcess().clickCheckout()`).
* **Robust Synchronizations:** Utilizes explicit waits through a centralized driver factory to completely eliminate flaky tests.
* **Allure Annotations:** Rich test documentation using `@Epic`, `@Feature`, `@Story`, `@Description`, and `@Severity` to provide business-readable reports.

---

## 📁 Project Structure

```text
SauceDemo/
│
├── .github/workflows/          # CI/CD pipelines (GitHub Actions configurations)
├── src/
│   ├── main/java/com/SauceDemo/Swanglabs/
│   │   ├── API/                # RestAssured API helpers (RegisterAPI, TasksApi)
│   │   ├── Bases/              # Base classes (BasePage)
│   │   ├── Config/             # Configuration utilities (CookieUtils, ENDPOINT)
│   │   ├── Factory/            # WebDriver Factory initialization
│   │   └── Pages/              # Page Object classes (LoginPage, InventoryPage, etc.)
│   │
│   └── src/test/java/com/SauceDemo/Swanglabs/
│       ├── Bases/              # Test Setup/Teardown (BaseTest)
│       └── TestCase/           # TestNG Test Suites (LoginTest, CheckoutTest, ProductTest)
│
├── pom.xml                     # Maven project dependencies and plugins
└── README.md                   # Project documentation
