package com.finsight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.params.provider.Arguments;

class TransactionValidatorTest {

    private TransactionValidator validator;

    @BeforeEach
    void setUp() {
        validator = new TransactionValidator();
    }

    // -----------------------------------------------------------------------
    // APPROVED cases (provided as example)
    // -----------------------------------------------------------------------

    static Stream<Arguments> provideApprovedCases() {
        return Stream.of(
            Arguments.of(new BigDecimal("0.01"),     "ACC-001"),
            Arguments.of(new BigDecimal("250.00"),   "ACC-007"),
            Arguments.of(new BigDecimal("9999.99"),  "ACC-100"),
            Arguments.of(new BigDecimal("10000.00"), "ACC-007")
        );
    }

    @ParameterizedTest(name = "amount={0}, account={1} → APPROVED")
    @MethodSource("provideApprovedCases")
    void testApprovedTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.APPROVED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // DECLINED cases
    // -----------------------------------------------------------------------

    static Stream<Arguments> provideDeclinedCases() {
        // TODO: Return a Stream of Arguments covering DECLINED scenarios (zero/negative amounts, amounts above the flag threshold, blank account IDs)
        
        return Stream.of(
            Arguments.of(new BigDecimal("0.00"), "ACC-007"),
            Arguments.of(new BigDecimal("-1.00"), "ACC-007"),
            Arguments.of(new BigDecimal("-500.00"), "ACC-007"),
            Arguments.of(new BigDecimal("50000.01"), "ACC-007"),
            Arguments.of(new BigDecimal("75000.00"), "ACC-007"),
            Arguments.of(new BigDecimal("500"), ""),
            Arguments.of(new BigDecimal("500"), "  "),
            Arguments.of(new BigDecimal("500"), null)
        );
    }

    @ParameterizedTest(name = "amount={0}, account=''{1}'' → DECLINED")
    @MethodSource("provideDeclinedCases")
    void testDeclinedTransactions(BigDecimal amount, String accountId) {
        // TODO: Assert that validate() returns DECLINED for each argument set
        assertEquals(ValidationResult.DECLINED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // FLAGGED cases
    // -----------------------------------------------------------------------

    static Stream<Arguments> provideFlaggedCases() {
        // TODO: Return a Stream of Arguments covering FLAGGED scenarios (amounts above the approve threshold up to and including the flag threshold)
        return Stream.of(
            Arguments.of(new BigDecimal("10000.01"), "ACC-007"),
            Arguments.of(new BigDecimal("50000.00"), "ACC-007"),
            Arguments.of(new BigDecimal("49999.99"), "ACC-200"),
            Arguments.of(new BigDecimal("25000.00"), "ACC-300")
        );
    }

    @ParameterizedTest(name = "amount={0}, account={1} → FLAGGED")
    @MethodSource("provideFlaggedCases")
    void testFlaggedTransactions(BigDecimal amount, String accountId) {
        // TODO: Assert that validate() returns FLAGGED for each argument set
        assertEquals(ValidationResult.FLAGGED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // Null account ID standalone test
    // -----------------------------------------------------------------------

    @Test
    void testNullAccountId() {
        // TODO: Assert that a valid amount with a null account ID returns DECLINED
        ValidationResult result = validator.validate(new BigDecimal(500),null);
        assertEquals(ValidationResult.DECLINED, result);
        //fail("Not yet implemented");
    }
}
