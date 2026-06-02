# README Comparison: Transaction Validator Assessment

## Option Summaries

### Option 1: Transaction Validator — Writing the Test Suite

Option 1 presents a straightforward test-completion task where candidates implement stubbed JUnit 5 test methods in `TransactionValidatorTest.java`. The `TransactionValidator` class is fully provided and immutable. Candidates write ~20–25 lines of test code across multiple test methods covering normal approved amounts, zero/negative amounts, boundary values, and invalid account IDs. This is a traditional unit testing task with clear requirements and direct assertion patterns.

**Strengths**: Focuses purely on test authoring; aligned with SDET role; clear separation between what's provided and what's required.

### Option 2: Transaction Classifier — Parameterized Test Coverage

Option 2 escalates the SDET skill by introducing JUnit 5 parameterized tests using `@ParameterizedTest` and `@MethodSource`. Candidates implement data provider methods and corresponding parameterized test methods for DECLINED and FLAGGED scenarios, while the APPROVED scenario is already worked. This tests both the SDET pattern (data-driven testing) and Java test authoring. Implementation is ~20–30 lines, including provider method signatures and parameterized assertions.

**Strengths**: Directly exercises SDET expertise; teaches a scalable testing pattern; reinforces Java stream and data source skills; mid-level complexity.

### Option 3: Transaction Validator — Catch the Regression

Option 3 is a two-part task: (1) write tests that expose a bug in the provided `TransactionValidator`, and (2) fix the bug in the production code. This mirrors real-world debugging and test-driven development workflows. Implementation spans both test writing (~15–18 lines) and production code fixes (~3–5 lines), totaling ~20–25 lines. The task requires reading the buggy code, understanding the regression, and validating the fix.

**Strengths**: Full SDLC cycle; real-world scenario; tests problem-solving and code comprehension; exercises Automation skill (finding/fixing defects).

---

## Scoring Evaluation (Out of 20)

### Option 1: Writing the Test Suite

**Matrix Alignment (8/10)**
- Covers all three required skills: Java (test method bodies), SDET (test design), Automation (test execution)
- Tests are in the correct modality (CODING). All three skills are coding-focused in the matrix.
- Highest-relevance skill is SDET (10), which is the primary focus. Java (9) and Automation (8) are secondary.
- The task emphasizes SDET via test structure and design, with Java language mechanics as a vehicle.
- **Deduction**: Doesn't fully differentiate the SDET skill from generic Java unit testing; feels more like "write basic JUnit tests" than showcasing SDET expertise.

**Feasibility (8/10)**
- Implementation estimate: ~20–25 lines of test code (assertions, test method bodies).
- Budget for PRIMARILY_CODING: ~20–30 lines of implementation.
- Fits comfortably within scope.
- All required libraries (JUnit 5) are standard in Maven/Java ecosystem.
- **Deduction**: Straightforward scope, but very basic for mid-level; could feel like entry-level testing.

**Total for Option 1: 16/20**

---

### Option 2: Parameterized Test Coverage

**Matrix Alignment (9/10)**
- Covers all three required skills: Java (parameterized test syntax, streams), SDET (parameterized testing pattern), Automation (data-driven test design).
- Tests are in the correct modality (CODING). All three skills are CODING-focused.
- Highest-relevance skill is SDET (10), which is the primary focus. The task explicitly asks for `@MethodSource` and parameterized patterns—core SDET techniques.
- Java (9) is tested via provider method signatures and data source handling (Streams API).
- Automation (8) is reinforced through data-driven test design and scalability thinking.
- **Reasoning**: This option directly teaches and validates parameterized testing, a signature SDET pattern. It moves beyond basic unit testing into test framework expertise.

**Feasibility (9/10)**
- Implementation estimate: ~25–30 lines (two `@MethodSource` provider methods with Stream/List operations + two parameterized test methods + one standalone test).
- Budget for PRIMARILY_CODING: ~20–30 lines of implementation.
- Fits comfortably within scope.
- All libraries (JUnit 5 with `@ParameterizedTest`, `@MethodSource`) are standard in Maven/Java ecosystem.
- One complete example is provided (approved cases), reducing cognitive load.
- **Reasoning**: Scoped appropriately for mid-level; not trivial, but achievable in the time budget.

**Total for Option 2: 18/20**

---

### Option 3: Catch the Regression

**Matrix Alignment (7/10)**
- Covers all three required skills: Java (test writing + production code fixing), SDET (test design + defect detection), Automation (debugging and fixing).
- Tests are in the correct modality (CODING). All skills are CODING-focused in the matrix.
- Highest-relevance skill is SDET (10) and Automation (8), which this task exercises well via defect identification and fix.
- Java (9) is tested, but split between two contexts (test and production).
- **Deduction**: The two-part structure, while realistic, dilutes focus. The test-writing portion is similar to Option 1; the code-fix portion is debugging (lower SDET/higher debugging). For a mid-level assessment, this may conflate debugging skills with SDET skills.

**Feasibility (6/10)**
- Implementation estimate: ~15–18 lines of test code + ~3–5 lines of production code fix = ~20–25 lines total.
- Budget for PRIMARILY_CODING: ~20–30 lines of implementation.
- Fits within scope, but the scope is split across two types of tasks (test authoring + bug fixing).
- **Concern**: The bug itself is not described; candidates must *find* the bug first, then understand it, then fix it. This adds cognitive overhead beyond pure implementation and may not be achievable in 45 minutes for a mid-level candidate without knowing the nature of the regression in advance.
- For mid-level candidates, this might feel ambiguous or frustrating (e.g., "I don't know what the bug is—how do I test for it?").
- **Reasoning**: The task description says "At least one test you write must fail against the current (buggy) implementation," implying trial-and-error. This is not ideal for a time-boxed assessment.

**Total for Option 3: 13/20**

---

## Detailed Reasoning

### Assessment Type Alignment

All three options target **PRIMARILY_CODING** with no written questions:
- **Option 1**: Pure test-authoring coding task; simple and direct.
- **Option 2**: Parameterized test coding; more advanced SDET pattern; validates the core skill.
- **Option 3**: Hybrid coding task (test + production); ambiguous starting point (bug discovery).

### Scope Budget Check (PRIMARILY_CODING: ~20–30 lines)

| Option | Implementation | Fit | Notes |
|--------|------------------|-----|-------|
| 1 | ~20–25 lines (test methods) | Yes | Fits well; straightforward scope. |
| 2 | ~25–30 lines (providers + parameterized methods) | Yes | Fits well; slightly higher complexity justified by SDET focus. |
| 3 | ~20–25 lines (split: ~18 test + ~5 fix) | Marginal | Fits scope but split across contexts; discovery overhead. |

### Skill Relevance and Modality

All three use **CODING** as the modality, which matches the matrix (all skills are CODING). However:

- **Option 1** tests SDET indirectly (via test structure); feels like generic Java testing.
- **Option 2** tests SDET *directly* (parameterized patterns, data-driven design); feels like real SDET work.
- **Option 3** tests SDET via defect detection (regression testing), but also requires production debugging—less pure SDET, more general QA.

### Mid-Level Calibration

For **mid-level** candidates:

- **Option 1**: May feel too basic; entry-level test writing.
- **Option 2**: Right level; requires understanding of JUnit 5 advanced patterns (parameterized tests) and stream handling; not trivial, but achievable with Java knowledge.
- **Option 3**: Appropriate difficulty, but the ambiguity of "find and fix the bug" without knowing the nature of the regression upfront could be frustrating. Better suited for a take-home or pair interview.

### Real-World Relevance

- **Option 1**: Generic test authoring; foundational.
- **Option 2**: Directly mirrors SDET workflows (data-driven testing, scalable test patterns); highly relevant.
- **Option 3**: Mirrors real debugging scenarios; highly relevant but dilutes focus on SDET skill.

---

## Selection

**Winner: Option 2 — Transaction Classifier: Parameterized Test Coverage**

### Rationale

Option 2 is the best fit for this assessment because it:

1. **Aligns perfectly with SDET focus** (highest-relevance skill at 10): The task directly teaches and validates parameterized test patterns (`@ParameterizedTest`, `@MethodSource`), which are core SDET techniques. This is not generic testing; it's SDET-specific.

2. **Balances all three skills appropriately**:
   - Java (9): Tested via provider method signatures, Stream operations, and parameterized test syntax.
   - SDET (10): Primary focus; data-driven test design and test framework patterns.
   - Automation (8): Reinforced through scalability thinking and data source management.

3. **Fits the scope budget**: ~25–30 lines of implementation (provider methods + parameterized tests) sits well within the PRIMARILY_CODING budget of ~20–30 lines.

4. **Achievable for mid-level**: The provided example (approved cases) scaffolds the approach. Candidates extend it to DECLINED and FLAGGED scenarios—not trivial, but well-scoped.

5. **No ambiguity**: Clear requirements, clear starting point (one working example), clear deliverables. Unlike Option 3, no trial-and-error bug hunting needed.

6. **Real-world relevance**: Parameterized testing is a standard SDET pattern used in enterprise test suites to reduce duplication and scale test coverage.

**Option 1** is too basic for mid-level and doesn't showcase SDET expertise as effectively.

**Option 3**, while interesting, splits focus between test authoring and production debugging, adds cognitive overhead (bug discovery), and may be frustrating in a time-boxed setting without upfront clarity on the bug.

---
