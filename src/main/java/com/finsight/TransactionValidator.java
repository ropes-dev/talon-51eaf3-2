package com.finsight;

import java.math.BigDecimal;
//import org.junit.jupiter.api.Test;

/**
 * Classifies payment transactions as APPROVED, FLAGGED, or DECLINED.
 *
 * Rules:
 *  - DECLINED  : amount <= 0, amount > 50_000, or accountId is null/blank
 *  - FLAGGED   : 10_000 < amount <= 50_000
 *  - APPROVED  : 0 < amount <= 10_000
 */
public class TransactionValidator {

    private static final BigDecimal ZERO        = BigDecimal.ZERO;
    private static final BigDecimal APPROVE_MAX = new BigDecimal("10000.00");
    private static final BigDecimal FLAG_MAX    = new BigDecimal("50000.00");

    // private final TransactionValidator vaildator   = new TransactionValidator ();
    //@ParamaterizedTest
    @MathordSource("providedFlaggedCases")

    public ValidationResult validate(BigDecimal amount, String accountId) {
        if (accountId == null || accountId.isBlank()) {
            return ValidationResult.DECLINED;
        }
        if (amount == null || amount.compareTo(ZERO) <= 0) {
            return ValidationResult.DECLINED;
        }
        if (amount.compareTo(FLAG_MAX) > 0) {
            return ValidationResult.DECLINED;
        }
        if (amount.compareTo(APPROVE_MAX) > 0) {
            return ValidationResult.FLAGGED;
        }
        return ValidationResult.APPROVED;
    }
    static Stream<Arguments>
    providedApprovedCases(){
        return Stream.of(
            Arguments.of(new
           BigDecimal(0.00) ),
           ValidationResult.DECLINED),
           Arguments.of(new
           BigDecimal("-0.01"),
            ValidationResult.DECLINED),

                Arguments.of(new
           BigDecimal("999.99"),
            ValidationResult.APPROVED),
        
                Arguments.of(new
        BigDecimal("1000"),
            ValidationResult.APPROVED),
            Arguments.of(new
        BigDecimal("1000.01"),
            ValidationResult.FLAGGED),

                Arguments.of(new
        BigDecimal("4999.99"),
            ValidationResult.FLAGGED),   
             Arguments.of(new
        BigDecimal("5000.00"),
            ValidationResult.FLAGGED),

            Arguments.of(new
        BigDecimal("5000.01"),
            ValidationResult.DECLINED),

             Arguments.of(new
        BigDecimal("1.00"),
            ValidationResult.APPROVED),
             Arguments.of(new
        BigDecimal("750.50"),
            ValidationResult.APPROVED),
             Arguments.of(new
        BigDecimal("1500.00"),
            ValidationResult.FLAGGED),
             Arguments.of(new
        BigDecimal("3000.00"),
            ValidationResult.FLAGGED),
             Arguments.of(new
        BigDecimal("7500.00"),
            ValidationResult.DECLINED)
        );
    }
}
