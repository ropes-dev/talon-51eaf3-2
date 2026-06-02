package com.finsight;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
        return Stream.of(
            // Zero amount
            Arguments.of(new BigDecimal("0.00"),      "ACC-007"),
            // Negative amount
            Arguments.of(new BigDecimal("-1.00"),     "ACC-007"),
            Arguments.of(new BigDecimal("-100.00"),   "ACC-007"),
            // Amount exceeds FLAG_MAX boundary
            Arguments.of(new BigDecimal("50000.01"),  "ACC-007"),
            Arguments.of(new BigDecimal("99999.99"),  "ACC-007"),
            // Blank account ID
            Arguments.of(new BigDecimal("500.00"),    ""),
            Arguments.of(new BigDecimal("500.00"),    "   ")
        );
    }

    @ParameterizedTest(name = "amount={0}, account=''{1}'' → DECLINED")
    @MethodSource("provideDeclinedCases")
    void testDeclinedTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.DECLINED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // FLAGGED cases
    // -----------------------------------------------------------------------

    static Stream<Arguments> provideFlaggedCases() {
        return Stream.of(
            // Just above APPROVE_MAX boundary
            Arguments.of(new BigDecimal("10000.01"), "ACC-007"),
            // Mid-range flagged amount
            Arguments.of(new BigDecimal("25000.00"), "ACC-007"),
            // Right at FLAG_MAX boundary
            Arguments.of(new BigDecimal("50000.00"), "ACC-007")
        );
    }

    @ParameterizedTest(name = "amount={0}, account={1} → FLAGGED")
    @MethodSource("provideFlaggedCases")
    void testFlaggedTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.FLAGGED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // Null account ID standalone test
    // -----------------------------------------------------------------------

    @Test
    void testNullAccountId() {
        assertEquals(ValidationResult.DECLINED, validator.validate(new BigDecimal("500.00"), null));
    }
}
