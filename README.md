# Transaction Classifier: Parameterized Test Coverage

## Overview

FinSight Systems' payment processing pipeline depends on a `TransactionValidator` that stamps each incoming transaction as **APPROVED**, **DECLINED**, or **FLAGGED**. The QA team has begun a JUnit 5 test class but it has a single working example and is missing entire boundary groups. You'll extend the approach using JUnit 5 parameterized tests to fill the coverage gaps — a common SDET pattern for scaling test suites with minimal duplication.

## File Structure

```
./
├── pom.xml                                        (PROVIDED)
├── src/
│   └── main/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidator.java      (PROVIDED – do not modify)
│               └── ValidationResult.java          (PROVIDED – enum)
│   └── test/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidatorTest.java  (EDIT THIS)
└── README.md
```

## How to Run and Test

**Opening the Terminal**:

- Click the Menu Path in the top left-hand corner.
- Click Terminal → New Terminal

Install dependencies and compile:

```bash
mvn compile
```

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

`TransactionValidatorTest.java` has one working example parameterized test (`testApprovedTransactions`) using `@ParameterizedTest` with `@MethodSource`. The data provider methods and test methods for `DECLINED` and `FLAGGED` cases are stubbed with `// TODO`, as is the standalone `testNullAccountId` test.

**What is provided:**
- `TransactionValidator.java` — fully implemented class under test; do not modify it.
- `ValidationResult.java` — enum with values `APPROVED`, `DECLINED`, `FLAGGED`.
- `TransactionValidatorTest.java` — one complete parameterized test method for `APPROVED` cases as a working example; stubs for `provideDeclinedCases()`, `provideFlaggedCases()`, the two corresponding `@ParameterizedTest` methods, and `testNullAccountId()`.

**Your task:**
- Implement the `@MethodSource` data provider methods to supply arguments for `DECLINED` and `FLAGGED` scenarios, including boundary values and invalid inputs (zero, negative, boundary thresholds, blank account IDs).
- Implement the corresponding `@ParameterizedTest` methods that consume those providers and assert the expected `ValidationResult`.
- Implement the standalone `testNullAccountId()` test.

### Sample Inputs and Outputs

These examples demonstrate the behavior of `validator.validate(amount, accountId)`:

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
