
package com.finance.dashboard.controller;

import com.finance.dashboard.model.*;
import com.finance.dashboard.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private TransactionRepository repo;

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {

        List<Transaction> list = repo.findAll();

        double income = list.stream()
                .filter(t -> t.getType() == Type.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = list.stream()
                .filter(t -> t.getType() == Type.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();

        Map<String, Object> res = new HashMap<>();
        res.put("totalIncome", income);
        res.put("totalExpense", expense);
        res.put("balance", income - expense);
        res.put("totalTransactions", list.size());

        return res;
    }
}
