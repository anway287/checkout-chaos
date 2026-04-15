# E-Commerce Selenium Test Suite

End-to-end UI automation for [SauceDemo](https://www.saucedemo.com) — a practice e-commerce site built for QA testing.

**Stack:** Java 11 · Selenium 4 · TestNG · Maven · ExtentReports

---

## What's Tested

| Module | Tests |
|---|---|
| Login | Valid login, locked-out user, wrong password, empty fields |
| Inventory | Product count, sorting by price/name, cart badge updates |
| Checkout | Full happy-path, form validation, item removal from cart |

---

## Project Structure

```
ecommerce-selenium-tests/
├── src/
│   ├── main/
│   │   ├── java/com/qaproject/
│   │   │   ├── pages/          # Page Objects (Login, Inventory, Cart, Checkout)
│   │   │   └── utils/          # DriverFactory, ConfigReader, ExtentReportManager, ScreenshotUtil
│   │   └── resources/
│   │       └── config.properties
│   └── test/
│       └── java/com/qaproject/tests/   # LoginTest, InventoryTest, CheckoutTest, BaseTest
├── testng.xml
└── pom.xml
```

---

## Setup

**Requirements**
- Java 11+
- Maven 3.6+
- Chrome (or Firefox / Edge)

No need to download ChromeDriver manually — WebDriverManager handles it automatically.

**Clone and install**
```bash
git clone <your-repo-url>
cd ecommerce-selenium-tests
mvn clean install -DskipTests
```

---

## Running Tests

Run the full suite:
```bash
mvn test
```

Run a specific test class:
```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=InventoryTest
mvn test -Dtest=CheckoutTest
```

Run headless (no browser window):
```bash
# Edit src/main/resources/config.properties
headless=true
mvn test
```

Run on a different browser:
```bash
# Edit config.properties
browser=firefox   # chrome | firefox | edge
```

---

## Configuration

All settings live in `src/main/resources/config.properties`:

```properties
base.url=https://www.saucedemo.com
browser=chrome
headless=false
implicit.wait=10
screenshot.on.failure=true
```

Credentials are already set to SauceDemo's public test accounts — no changes needed.

---

## Test Reports

After running, an HTML report is generated at:
```
test-output/ExtentReport.html
```

Open it in any browser. Failed tests include a screenshot automatically.

---

## Design Patterns Used

**Page Object Model (POM)** — each page has its own class with locators and actions. Tests only call page methods, not raw Selenium commands. This keeps tests readable and easy to maintain when the UI changes.

**ThreadLocal WebDriver** — tests can run in parallel without drivers interfering with each other. Configured in `testng.xml` with `parallel="methods"`.

**BaseTest** — handles driver setup/teardown and report wiring so individual test classes stay clean.

---

## SauceDemo Test Accounts

| Username | Behavior |
|---|---|
| `standard_user` | Normal user — all features work |
| `locked_out_user` | Login blocked — error shown |
| `performance_glitch_user` | Slow load times |

Password for all accounts: `secret_sauce`
