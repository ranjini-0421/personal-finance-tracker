package com.example.personalfinancetracker.service;

import com.example.personalfinancetracker.model.*;
import com.example.personalfinancetracker.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class FinanceService {
    @Autowired private UserRepository userRepo;
    @Autowired private TransactionRepository transactionRepo;

    public User createUser(String name, double balance) {
        User user = new User();
        user.setName(name);
        user.setBalance(balance);
        return userRepo.save(user);
    }

    @Transactional
    public Transaction addTransaction(Long userId, String type, double amount, String category) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        Transaction t = new Transaction(type, amount, category, user);

        if ("Income".equalsIgnoreCase(type)) {
            user.setBalance(user.getBalance() + amount);
        } else {
            user.setBalance(user.getBalance() - amount);
        }

        userRepo.save(user);
        return transactionRepo.save(t);
    }

    public List<Transaction> getTransactions(Long userId) {
        User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return user.getTransactions();
    }

    public User getUser(Long userId) {
        return userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
    }

}
