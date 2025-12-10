package com.example.bfsi.ledger_service.repository;

import com.example.bfsi.ledger_service.entity.Ledger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LedgerRepository extends JpaRepository<Ledger, Long> {
    // Optional: custom query methods if needed
}