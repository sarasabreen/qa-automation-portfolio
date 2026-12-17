# Test Design Techniques — Quick Reference (with examples)

A practical cheat sheet I use for deriving test cases from requirements.

## 1. Equivalence Partitioning
Divide inputs into classes where behaviour should be the same; test one value per class.

**Example — password field (8–20 characters):**
- Too short: `abc123` (6 chars) — invalid
- Valid: `abc12345` (8 chars) — valid
- Valid: `abcdefghij1234567890` (20 chars) — valid
- Too long: 21 chars — invalid

## 2. Boundary Value Analysis
Test the edges of each valid range: min−1, min, min+1, max−1, max, max+1.

**Example — age allowed 18–60:** test 17, 18, 19, 59, 60, 61.

## 3. Decision Table Testing
Use when business rules combine multiple conditions.

**Example — discount rules:**

| Member? | Order ≥ €50? | Expected discount |
|---|---|---|
| No | No | 0% |
| No | Yes | 5% |
| Yes | No | 10% |
| Yes | Yes | 15% |

## 4. State Transition Testing
Use for workflows with statuses.

**Example — order states:** `CREATED → PAID → SHIPPED → DELIVERED`; also `CREATED → CANCELLED`, `PAID → REFUNDED`.
Test valid transitions, invalid transitions (e.g., `DELIVERED → CANCELLED`), and repeated actions (double-click pay).

## 5. Use Case / Scenario Testing
Test realistic end-to-end journeys: standard user buys one item; guest continues shopping; user with saved address checks out.

## 6. Error Guessing & Exploratory Testing
Use experience and heuristics: empty fields, spaces-only input, SQL/special characters, very long text, rapid clicks, back button after payment, session timeout, browser back/refresh mid-flow.

## 7. Risk-Based Prioritisation
Rank by impact × likelihood: checkout and payment failures = highest risk; cosmetic footer alignment = lowest.

## 8. Checklist for a Login Page
- Valid credentials → dashboard
- Invalid username / invalid password / both invalid
- Empty fields, spaces-only fields
- Locked / disabled account
- Case sensitivity of email
- Forgot password flow
- Remember me / session expiry
- Account lockout after N failed attempts
- SQL injection / XSS strings
- Keyboard navigation (Tab, Enter)
- Copy/paste restrictions
- Rate limiting / CAPTCHA
