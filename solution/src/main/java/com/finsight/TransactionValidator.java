package com.finsight;

import java.math.BigDecimal;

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
}
