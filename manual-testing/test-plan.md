# Test Plan — SauceDemo E-Commerce Demo Application

**Author:** Sara Sabreen  
**Version:** 1.0  
**Application:** https://www.saucedemo.com/ (public demo site)  
**Test types:** Functional, regression, smoke, exploratory, UI/UX, basic accessibility

---

## 1. Objective
Verify the core purchasing flow of the SauceDemo application — login, product listing and sorting, shopping cart, and checkout — and confirm that key user journeys work as expected across supported users and browsers.

## 2. Scope

**In scope**
- User authentication: standard user, locked-out user, invalid credentials
- Inventory page: product display, sorting by name and price
- Shopping cart: add/remove products, badge count, cart persistence
- Checkout: customer information validation, order overview, order confirmation
- Basic UI consistency and English localisation

**Out of scope**
- Performance/load testing
- Security/penetration testing
- Payment processing (demo application)
- Backend/API implementation (covered separately in `api-testing/`)

## 3. Test Strategy
- **Smoke testing:** critical happy paths before deeper testing
- **Functional testing:** test cases derived from requirements and user flows
- **Regression testing:** full suite before release
- **Exploratory testing:** time-boxed sessions around cart edge cases and checkout validation
- **Risk-based prioritisation:** checkout and login failures have the highest business impact

## 4. Test Environment
- Browser: Google Chrome (latest stable), headless and headed runs
- Operating system: macOS / Linux (GitHub Actions)
- Test data: standard user, locked-out user, sample checkout details
- Tools: manual test cases, Selenium 4 + Java, TestNG, Postman

## 5. Entry Criteria
- Application is reachable at the test URL
- Test accounts and sample test data are available
- Test cases are reviewed and ready

## 6. Exit Criteria
- All planned test cases executed
- No open Critical/High severity defects
- Smoke and regression suites pass
- Test summary report shared

## 7. Risks and Mitigations
| Risk | Impact | Mitigation |
|---|---|---|
| Demo site downtime or changes | Tests fail for environment reasons | Re-run and inspect logs; keep locators maintainable |
| Shared demo data resets | Cart state lost | Each test creates its own cart state |
| Mock/demo checkout only | Limited real payment coverage | Out of scope; noted explicitly |
| Browser-specific UI issues | Missed defects | Run in Chrome and Firefox, plus responsive checks |

## 8. Deliverables
- Test plan
- Test cases
- Bug reports
- Test summary report (pass/fail counts, defects, risks)
