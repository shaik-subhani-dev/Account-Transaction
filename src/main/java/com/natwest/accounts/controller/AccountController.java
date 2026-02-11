package com.natwest.accounts.controller;

import com.natwest.accounts.model.requestmodel.AccountConsentRequest;
import com.natwest.accounts.service.AccountsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("open-banking/v4.0/aisp/")
public class AccountController {

    private final AccountsService accountsService;

    public AccountController(AccountsService accountsService) {
        this.accountsService = accountsService;
    }

    @PostMapping("account-access-consents")
    public ResponseEntity<?> getAccessConsent(
            @RequestHeader("Authorization") String authorization,
            @RequestBody AccountConsentRequest accountConsentRequest) {
        return ResponseEntity.ok(this.accountsService.getAccountAccessConsents(authorization, accountConsentRequest));
    }

    @RequestMapping("accounts")
    public ResponseEntity<?> getAccounts(
            @RequestHeader("Authorization") String authorization) {
        return ResponseEntity.ok(accountsService.getAllAccounts(authorization));
    }

    @GetMapping("accounts/{accountId}/transactions")
    public ResponseEntity<?> getTransactions(
            @RequestHeader("Authorization") String authorization,
            @PathVariable String accountId) {
        return ResponseEntity.ok(accountsService.getTransactions(authorization, accountId));
    }


}
