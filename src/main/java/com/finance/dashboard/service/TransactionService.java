
package com.finance.dashboard.service;

import com.finance.dashboard.model.Transaction;
import com.finance.dashboard.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction save(Transaction t) {
        if (t.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }
        return repo.save(t);
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Transaction update(Long id, Transaction newT) {
        Transaction existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        existing.setAmount(newT.getAmount());
        existing.setType(newT.getType());
        existing.setCategory(newT.getCategory());
        existing.setDate(newT.getDate());
        existing.setNotes(newT.getNotes());

        return repo.save(existing);
    }
}
