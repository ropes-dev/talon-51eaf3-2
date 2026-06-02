# Transaction Validator: Writing the Test Suite

## Overview

FinSight Systems processes thousands of financial transactions daily across its risk management platform. You've been handed a `TransactionValidator` — a core classification engine that routes transactions to **APPROVED**, **DECLINED**, or **FLAGGED** status based on amount and account metadata. The existing test file is skeletal: only a handful of happy-path stubs are in place. Your job is to complete the JUnit 5 test suite to give the team confidence before the next release.

## File Structure

```
./
├── pom.xml                                        (provided)
├── src/
│   └── main/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidator.java      (provided – do not modify)
│   └── test/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidatorTest.java  (edit – complete the test methods)
└── README.md
```

## How to Run and Test

**Opening the Terminal**:

- Click the Menu Path in the top left-hand corner.
- Click Terminal → New Terminal

Compile and run the test suite:

```bash
mvn test
```

To run a specific test class:

```bash
mvn test -Dtest=TransactionValidatorTest
```

> Ropes does not score based on test cases passed — we just provide them to help you validate incremental progress.

## [REQUIRED] Your Tasks

### Task 1 — Complete the JUnit 5 Test Suite

`TransactionValidatorTest.java` contains stubbed test methods with `// TODO` markers. Complete each method so the suite fully exercises the `TransactionValidator`.

**What is provided:**
- `TransactionValidator.java` — the fully-implemented class under test; do not modify it.
- `TransactionValidatorTest.java` — a partial test class with stubs for each outcome group (normal, zero/invalid, and high-amount boundary cases) and `@BeforeEach` setup already wired.

**Your task:**
- Implement each stubbed test method to assert the correct `ValidationResult` (`APPROVED`, `DECLINED`, or `FLAGGED`) for the described scenario.
- Cover: normal approved amounts, zero/negative amounts, exact boundary values between tiers, and amounts that exceed the high-value threshold.
- Add at least one test for an invalid account ID (null or blank) that should produce `DECLINED`.

### Sample Inputs and Outputs

| Amount      | Account ID   | Expected Result |
|-------------|--------------|-----------------|
| `500.00`    | `"ACC-001"`  | `APPROVED`      |
| `0.00`      | `"ACC-001"`  | `DECLINED`      |
| `-100.00`   | `"ACC-001"`  | `DECLINED`      |
| `10000.00`  | `"ACC-001"`  | `APPROVED`      |
| `10000.01`  | `"ACC-001"`  | `FLAGGED`       |
| `50000.00`  | `"ACC-001"`  | `FLAGGED`       |
| `50000.01`  | `"ACC-001"`  | `DECLINED`      |
| `1000.00`   | `""`         | `DECLINED`      |
