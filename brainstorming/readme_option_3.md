# Transaction Validator: Catch the Regression

## Overview

FinSight Systems recently refactored its `TransactionValidator` and shipped a regression that no test caught. The QA lead has asked you — the new SDET on the team — to both write the missing boundary tests that would have caught the defect and fix the faulty logic. This is a two-part task that mirrors the shift-left testing mandate at the heart of the role.

## File Structure

```
./
├── pom.xml                                        (provided)
├── src/
│   └── main/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidator.java      (edit – fix the bug)
│               └── ValidationResult.java          (provided – enum)
│   └── test/
│       └── java/
│           └── com/finsight/
│               └── TransactionValidatorTest.java  (edit – add the missing tests)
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

Run only your test class:

```bash
mvn test -Dtest=TransactionValidatorTest
```

> Ropes does not score based on test cases passed — we just provide them to help you validate incremental progress.

## [REQUIRED] Your Tasks

### Task 1 — Write the Tests That Expose the Bug

`TransactionValidatorTest.java` has passing tests for basic APPROVED amounts only. The boundary and invalid-input groups are stubbed with `// TODO`.

**What is provided:**
- `TransactionValidator.java` — the class under test; it contains a bug.
- `ValidationResult.java` — enum with values `APPROVED`, `DECLINED`, `FLAGGED`.
- `TransactionValidatorTest.java` — passing tests for mid-range approved amounts; stubs for boundary, zero/negative, high-amount, and invalid account ID cases.

**Your task:**
- Implement the stubbed test methods to verify the correct `ValidationResult` at each boundary and invalid-input scenario.
- At least one test you write must fail against the current (buggy) implementation, demonstrating you've identified the regression.

### Task 2 — Fix the Bug in `TransactionValidator`

Once your tests expose the regression, correct the logic in `TransactionValidator.java` so all tests pass.

**Your task:**
- Identify the faulty boundary condition in the classification logic.
- Apply the minimal fix so the full test suite turns green.

### Sample Inputs and Outputs

| Amount      | Account ID   | Expected Result |
|-------------|--------------|-----------------|
| `500.00`    | `"ACC-002"`  | `APPROVED`      |
| `10000.00`  | `"ACC-002"`  | `APPROVED`      |
| `10000.01`  | `"ACC-002"`  | `FLAGGED`       |
| `50000.00`  | `"ACC-002"`  | `FLAGGED`       |
| `50000.01`  | `"ACC-002"`  | `DECLINED`      |
| `0.00`      | `"ACC-002"`  | `DECLINED`      |
| `-50.00`    | `"ACC-002"`  | `DECLINED`      |
| `999.99`    | `""`         | `DECLINED`      |
