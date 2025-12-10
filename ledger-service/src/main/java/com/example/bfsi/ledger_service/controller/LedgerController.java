package com.example.bfsi.ledger_service.controller;


import com.example.bfsi.ledger_service.entity.Ledger;
import com.example.bfsi.ledger_service.repository.LedgerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/ledger")
@RequiredArgsConstructor
public class LedgerController {

    private final LedgerRepository ledgerRepository;

    // Get all ledger entries
    @GetMapping
    public List<Ledger> getAllEntries() {
        return ledgerRepository.findAll();
    }

    // Get ledger entry by ID
    @GetMapping("/{id}")
    public Ledger getLedgerById(@PathVariable Long id) {
        return ledgerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ledger entry not found with id " + id));
    }

    // Create a new ledger entry
    @PostMapping
    public Ledger createEntry(@RequestBody Ledger ledger) {
        ledger.setTransactionTime(LocalDateTime.now());
        return ledgerRepository.save(ledger);
    }

    // Update ledger status
    @PutMapping("/{id}/status")
    public Ledger updateStatus(@PathVariable Long id, @RequestParam String status) {
        Ledger ledger = ledgerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ledger entry not found with id " + id));
        ledger.setStatus(status);
        return ledgerRepository.save(ledger);
    }
}

