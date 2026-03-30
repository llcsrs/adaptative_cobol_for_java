package com.legacy.modernized.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class AccountService {
    // Initial balance of 1000.00 to match data.cob
    private final AtomicReference<BigDecimal> balance = new AtomicReference<>(new BigDecimal("1000.00"));

    public BigDecimal getBalance() {
        return balance.get();
    }

    public BigDecimal credit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Credit amount must be positive");
        }
        return balance.accumulateAndGet(amount, BigDecimal::add);
    }

    public BigDecimal debit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Debit amount must be positive");
        }
        while (true) {
            BigDecimal currentBalance = balance.get();
            if (currentBalance.compareTo(amount) < 0) {
                throw new IllegalArgumentException("Insufficient funds for this debit.");
            }
            BigDecimal newBalance = currentBalance.subtract(amount);
            if (balance.compareAndSet(currentBalance, newBalance)) {
                return newBalance;
            }
        }
    }
}
