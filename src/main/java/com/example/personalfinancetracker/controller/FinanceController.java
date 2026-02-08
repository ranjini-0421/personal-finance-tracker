package com.example.personalfinancetracker.controller;

import com.example.personalfinancetracker.model.*;
import com.example.personalfinancetracker.service.FinanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/finance")
@CrossOrigin(origins = "*")

public class FinanceController {
    @Autowired private FinanceService financeService;

    @PostMapping("/user")
    public User createUser(@RequestParam String name, @RequestParam double balance) {
        return financeService.createUser(name, balance);
    }

    @PostMapping("/transaction")
    public Transaction addTransaction(@RequestParam Long userId, @RequestParam String type,
                                      @RequestParam double amount, @RequestParam String category) {
        return financeService.addTransaction(userId, type, amount, category);
    }

    @GetMapping("/user/{userId}")
    public User getUser(@PathVariable Long userId) {
        return financeService.getUser(userId);
    }

    @GetMapping("/user/{userId}/transactions")
    public List<Transaction> getTransactions(@PathVariable Long userId) {
        return financeService.getTransactions(userId);
    }

}
