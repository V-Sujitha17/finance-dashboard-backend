
package com.finance.dashboard.controller;

import com.finance.dashboard.model.*;
import com.finance.dashboard.repository.TransactionRepository;
import com.finance.dashboard.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @Autowired
    private TransactionRepository repo;

    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        return service.save(t);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id, @RequestBody Transaction t) {
        return service.update(id, t);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }

    @GetMapping("/filter")
    public List<Transaction> filter(@RequestParam(required = false) Type type,
                                   @RequestParam(required = false) String category) {
        if (type != null) return repo.findByType(type);
        if (category != null) return repo.findByCategory(category);
        return service.getAll();
    }
}
