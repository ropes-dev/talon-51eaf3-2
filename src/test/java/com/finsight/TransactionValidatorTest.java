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
        return Stream.of(
           Arguments.of(new BigDecimal("0.0"),     ""),
            Arguments.of(new BigDecimal("-1"),   "ACC-007"),
            Arguments.of(new BigDecimal("10000.01"),  "ACC-100"),
            Arguments.of(new BigDecimal("200000.00"), "ACC-007")  //Could not find where the threshold was in the readme
        );
    }


    @ParameterizedTest(name = "amount={0}, account={1} → DECLINE")
    @MethodSource("provideDeclineCases")
    void testDeclineTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.DECLINED, validator.validate(amount, accountId));
    }

    // -----------------------------------------------------------------------
    // FLAGGED cases
    // -----------------------------------------------------------------------
//I run ouit ot time crating the last one
    
    static Stream<Arguments> provideFlaggedCases() {
        return Stream.of(
           Arguments.of(new BigDecimal("0.0"),     ""),
            Arguments.of(new BigDecimal("-1"),   "ACC-007"),
            Arguments.of(new BigDecimal("10000.01"),  "ACC-100"),
            Arguments.of(new BigDecimal("200000.00"), "ACC-007")  //Could not find where the threshold was in the readme
        );
    }


    @ParameterizedTest(name = "amount={0}, account={1} → DECLINE")
    @MethodSource("provideDeclineCases")
    void testDeclineTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.DECLINED, validator.validate(amount, accountId));
    }


    @ParameterizedTest(name = "amount={0}, account={1} → APPROVED")
    @MethodSource("provideApprovedCases")
    void testFlaggedTransactions(BigDecimal amount, String accountId) {
        assertEquals(ValidationResult.DECLINED, validator.validate(amount, accountId));
    }

    @ParameterizedTest(name = "amount={0}, account=''{1}'' → DECLINED")
    @MethodSource("provideDeclinedCases")
    void testDeclinedTransactions(BigDecimal amount, String accountId) {
        // TODO: Assert that validate() returns DECLINED for each argument set
    }
    }

    @ParameterizedTest(name = "amount={0}, account={1} → FLAGGED")
    @MethodSource("provideFlaggedCases")
    void testFlaggedTransactions(BigDecimal amount, String accountId) {
        // TODO: Assert that validate() returns FLAGGED for each argument set
    }

    // -----------------------------------------------------------------------
    // Null account ID standalone test
    // -----------------------------------------------------------------------

    @Test
    void testNullAccountId() {
        // TODO: Assert that a valid amount with a null account ID returns DECLINED
        fail("Not yet implemented");
    }
}
