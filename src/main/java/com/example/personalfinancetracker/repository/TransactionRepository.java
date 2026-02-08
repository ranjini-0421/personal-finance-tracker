package com.example.personalfinancetracker.repository;

import com.example.personalfinancetracker.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
