# QA Automation Portfolio — Selenium 4 · Java · TestNG · Postman

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.27-43B02A?logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-7.10-EF7D00)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white)
![GitHub Actions](https://img.shields.io/badge/CI-GitHub%20Actions-2088FF?logo=githubactions&logoColor=white)
![Postman](https://img.shields.io/badge/API%20Testing-Postman-FF6C37?logo=postman&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green)
![CI](https://github.com/sarasabreen/qa-automation-portfolio/actions/workflows/maven-tests.yml/badge.svg)

## About this project

A hands-on QA portfolio project built on the public **SauceDemo** e-commerce demo application and the public **Restful Booker** API. It demonstrates my end-to-end QA skills: test planning, test case design, UI automation with the Page Object Model, API testing, and CI.

**Author:** Sara Sabreen — QA Engineer | Manual & Automation Testing | Berlin, Germany  
**LinkedIn:** [linkedin.com/in/sara-sabreen-noushad](https://www.linkedin.com/in/sara-sabreen-noushad)

---

## What's inside

| Area | Contents |
|---|---|
| **UI Automation** | Selenium WebDriver 4, Java 17, TestNG, Page Object Model, Maven |
| **Test Scenarios** | Login (valid, invalid, locked-out user), inventory sorting (name, price), cart badge and cart contents, full checkout flow |
| **Manual QA** | Test plan, 20 test cases, bug report template with severity/priority guide |
| **API Testing** | Postman collection with 7 requests: health check, auth, create, read, update, delete and verify deletion |
| **SQL** | E-commerce practice schema + 10 QA queries (orphans, duplicates, totals mismatch, ranking, reporting) |
| **Test Design** | Cheat sheet covering equivalence partitioning, BVA, decision tables, state transitions, exploratory testing |
| **CI/CD** | GitHub Actions workflow running the TestNG suite in headless Chrome on push, PR and a daily schedule; uploads Surefire reports |

---

## Tech stack

- **Language:** Java 17
- **UI Automation:** Selenium WebDriver 4.27
- **Test Framework:** TestNG 7.10
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **API Testing:** Postman (Collection v2.1)
- **CI:** GitHub Actions
- **Practice Applications:** [saucedemo.com](https://www.saucedemo.com/) · [restful-booker.herokuapp.com](https://restful-booker.herokuapp.com/)

---

## Project structure

```
qa-automation-portfolio/
├── .github/workflows/
│   └── maven-tests.yml              # CI: runs tests on push / PR
├── api-testing/
│   ├── README.md
│   └── postman/
│       └── RestfulBooker_QA.postman_collection.json
├── manual-testing/
│   ├── README.md
│   ├── test-plan.md
│   ├── test-cases.md
│   └── bug-report-template.md
├── sql/
│   ├── schema.sql
│   ├── queries.sql
│   └── README.md
├── docs/
│   └── test-design-cheatsheet.md
├── src/test/
│   ├── java/com/sarasabreen/qa/
│   │   ├── base/BaseTest.java        # WebDriver setup/teardown, headless config
│   │   ├── config/ConfigReader.java  # Reads config.properties / system properties
│   │   ├── pages/                    # Page Object classes (Login, Inventory, Cart, Checkout)
│   │   └── tests/                    # LoginTest, InventoryTest, CartCheckoutTest
│   └── resources/config.properties
├── pom.xml
├── testng.xml
└── README.md
```

---

## Test coverage (UI automation)

| Test class | Scenarios |
|---|---|
| `LoginTest` | Valid login, invalid password error, locked-out user error |
| `InventoryTest` | Six products displayed, sort by name Z–A, sort by price low–high |
| `CartCheckoutTest` | Add to cart updates badge/cart, complete checkout flow |

---

## How to run locally

### Prerequisites
- Java 17+
- Maven 3.9+
- Google Chrome (Selenium Manager resolves the driver automatically)

### Run in headless mode (default)
```bash
mvn clean test
```

### Run in headed mode (watch the browser)
```bash
mvn clean test -Pheaded
```

### Run a single test class
```bash
mvn -Dtest=LoginTest test
```

Test results are written to `target/surefire-reports/`.

---

## API testing

Open Postman → **Import** → `api-testing/postman/RestfulBooker_QA.postman_collection.json`.

Run the collection in order with **Collection Runner**. The collection:
- Verifies status codes and response fields with `pm.test`
- Extracts and reuses the auth token
- Chains `bookingId` across create → get → update → delete → verify deletion (404)

---

## Manual testing artifacts

See [`manual-testing/`](manual-testing/):
- [`test-plan.md`](manual-testing/test-plan.md)
- [`test-cases.md`](manual-testing/test-cases.md)
- [`bug-report-template.md`](manual-testing/bug-report-template.md)

---

## Roadmap

- [ ] Add screenshot capture on test failure / Extent-style reporting
- [ ] Add Playwright + TypeScript E2E suite
- [ ] Add API automation in code (RestAssured or Playwright API)
- [ ] Add data-driven tests with TestNG DataProvider
- [ ] Add GitHub Actions workflow status and test report screenshot

---

## License

This project is licensed under the MIT License — see [LICENSE](LICENSE).
