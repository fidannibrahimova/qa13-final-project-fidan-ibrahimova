# QA13 Final Project — UI & API Test Automation

Test automation framework for [automationexercise.com](https://automationexercise.com), built as the final project of the QA13 AUTO course (DevHub Academy).

The project covers both the **web UI** (Selenium WebDriver) and the **backend API** (RestAssured). All tests are managed and run with **TestNG**.

## Technologies

| Tool | Version |
|---|---|
| Java (JDK) | 17+ |
| Maven | build tool, all dependencies in `pom.xml` |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.12.0 |
| RestAssured | 6.3.0 |
| Browser | Google Chrome |
| IDE | IntelliJ IDEA |

## Project Structure

```
qa13-final-project-fidan-ibrahimova/
├── pom.xml
├── testng.xml
├── README.md
└── src/test/java/
    ├── base/
    │   └── BaseTest.java          // opens/closes the browser, blocks ads, login helper
    ├── ui/
    │   ├── RegisterTest.java
    │   ├── LoginTest.java
    │   ├── ProductTest.java
    │   ├── CartTest.java
    │   └── HomeTest.java
    ├── api/
    │   ├── ProductApiTest.java
    │   └── AccountApiTest.java
    └── utils/
        └── TestDataUtil.java      // test user data, unique email generator
```

## How to Run

**Option 1 — IntelliJ IDEA:**
Right-click `testng.xml` → **Run '...testng.xml'**

**Option 2 — Terminal:**
```bash
mvn clean test
```

Chrome must be installed. Selenium Manager downloads the matching driver automatically.

## Automated Tests

### UI Tests (Selenium) — 10 tests

| # | Test | Class | Groups |
|---|---|---|---|
| 1 | User registration | `RegisterTest` | ui, smoke |
| 2 | Login with valid credentials | `LoginTest` | ui, smoke |
| 3 | Login with invalid credentials | `LoginTest` | ui, smoke |
| 4 | Logout redirects to login page | `LoginTest` | ui, smoke |
| 5 | Add product to cart (hover with `Actions`, `SoftAssert`) | `CartTest` | ui, smoke |
| 6 | Registration with existing email | `RegisterTest` | ui, regression |
| 7 | Product search (`@DataProvider` with 3 search terms) | `ProductTest` | ui, regression |
| 8 | Product details | `ProductTest` | ui, regression |
| 10 | Remove product from cart | `CartTest` | ui, regression |
| 12 | Subscription | `HomeTest` | ui, regression |

### API Tests (RestAssured) — 14 tests

| # | Endpoint | Method | Expected | Groups |
|---|---|---|---|---|
| 1 | `/productsList` | GET | 200, products list | api, smoke |
| 2 | `/productsList` | POST | 405, method not supported | api, regression |
| 3 | `/brandsList` | GET | 200, brands list | api, regression |
| 4 | `/brandsList` | PUT | 405, method not supported | api, regression |
| 5 | `/searchProduct` | POST | 200, searched products | api, smoke |
| 6 | `/searchProduct` (no parameter) | POST | 400, bad request | api, regression |
| 7 | `/verifyLogin` (valid) | POST | 200, User exists! | api, smoke |
| 8 | `/verifyLogin` (no email) | POST | 400, bad request | api, regression |
| 9 | `/verifyLogin` | DELETE | 405, method not supported | api, regression |
| 10 | `/verifyLogin` (invalid) | POST | 404, User not found! | api, regression |
| 11 | `/createAccount` | POST | 201, User created! | api, smoke |
| 12 | `/deleteAccount` | DELETE | 200, Account deleted! | api, smoke |
| 13 | `/updateAccount` | PUT | 200, User updated! | api, regression |
| 14 | `/getUserDetailByEmail` | GET | 200, user details | api, regression |

The account tests run as an end-to-end chain using `priority`:
`createAccount → verifyLogin → getUserDetailByEmail → updateAccount → deleteAccount`

## Key Features

- **TestNG:** groups (`ui`, `api`, `smoke`, `regression`), `@DataProvider`, `SoftAssert`, `priority`, single `testng.xml` for all tests
- **Explicit waits only** (`WebDriverWait` + `ExpectedConditions`), no `Thread.sleep()`
- **Unique test data** — a new email is generated for every registration, so tests pass on repeated runs
- **Reusable helper methods** — `login`, `signUp`, `addBlueTopToCart`, `buildAccountData`
- **Ad blocking** with `ChromeOptions`, so Google ads on the site do not make tests flaky
- **Page Object Model:** not applied in this version

## Test Results

![Test results](images/test-results.png)
