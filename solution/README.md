# Transaction Classifier: Parameterized Test Coverage

## Overview

FinSight Systems' payment processing pipeline depends on a `TransactionValidator` that stamps each incoming transaction as **APPROVED**, **DECLINED**, or **FLAGGED**. The QA team has begun a JUnit 5 test class but it relies on duplicated test methods and is missing entire boundary groups. You'll refactor the approach to use JUnit 5 parameterized tests and fill the coverage gaps — a common SDET pattern for scaling test suites with minimal duplication.

## File Structure

```
./
├── pom.xml                                        (provided)
├── src/
│   └── main/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidator.java      (provided – do not modify)
│               └── ValidationResult.java          (provided – enum)
│   └── test/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidatorTest.java  (edit – implement parameterized tests)
└── README.md
```

## How to Run and Test

**Opening the Terminal**:

- Click the Menu Path in the top left-hand corner.
- Click Terminal → New Terminal

Compile and run all tests:

```bash
mvn test
```

Run only your test class:

```bash
mvn test -Dtest=TransactionValidatorTest
```

> Ropes does not score based on test cases passed — we just provide them to help you validate incremental progress.

## [REQUIRED] Your Tasks

### Task 1 — Implement Parameterized Tests for Transaction Classification

`TransactionValidatorTest.java` has one working example test using `@ParameterizedTest` with `@MethodSource` for approved amounts. The test data provider method and test methods for `DECLINED` and `FLAGGED` cases are stubbed with `// TODO`.

**What is provided:**
- `TransactionValidator.java` — fully implemented class under test; do not modify it.
- `ValidationResult.java` — enum with values `APPROVED`, `DECLINED`, `FLAGGED`.
- `TransactionValidatorTest.java` — one complete parameterized test method for APPROVED cases; stubs for `providedDeclinedCases()`, `providedFlaggedCases()`, the two corresponding test methods, and a `testNullAccountId()` individual test.

**Your task:**
- Implement the `@MethodSource` data provider methods to supply arguments for DECLINED and FLAGGED scenarios, including boundary values and invalid inputs (zero, negative, boundary thresholds, null/blank account IDs).
- Implement the corresponding `@ParameterizedTest` methods that consume those providers and assert the expected `ValidationResult`.
- Implement the standalone `testNullAccountId()` test.

### Sample Inputs and Outputs

| Amount      | Account ID   | Expected Result |
|-------------|--------------|-----------------|
| `250.00`    | `"ACC-007"`  | `APPROVED`      |
| `10000.00`  | `"ACC-007"`  | `APPROVED`      |
| `10000.01`  | `"ACC-007"`  | `FLAGGED`       |
| `50000.00`  | `"ACC-007"`  | `FLAGGED`       |
| `50000.01`  | `"ACC-007"`  | `DECLINED`      |
| `0.00`      | `"ACC-007"`  | `DECLINED`      |
| `-1.00`     | `"ACC-007"`  | `DECLINED`      |
| `500.00`    | `null`       | `DECLINED`      |
