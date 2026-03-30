package com.legacy.modernized.controller;

import com.legacy.modernized.dto.AmountRequest;
import com.legacy.modernized.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/balance")
    public ResponseEntity<Map<String, Object>> getBalance() {
        return ResponseEntity.ok(Map.of("balance", accountService.getBalance()));
    }

    @PostMapping("/credit")
    public ResponseEntity<Map<String, Object>> credit(@RequestBody AmountRequest request) {
        try {
            BigDecimal newBalance = accountService.credit(request.getAmount());
            return ResponseEntity.ok(Map.of(
                "message", "Amount credited",
                "balance", newBalance
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/debit")
    public ResponseEntity<Map<String, Object>> debit(@RequestBody AmountRequest request) {
        try {
            BigDecimal newBalance = accountService.debit(request.getAmount());
            return ResponseEntity.ok(Map.of(
                "message", "Amount debited",
                "balance", newBalance
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
