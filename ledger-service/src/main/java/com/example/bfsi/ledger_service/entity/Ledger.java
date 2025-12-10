package com.example.bfsi.ledger_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "ledger_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ledger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String transactionId;  // reference to Payment ID or UPI/NEFT txn ID

    private String fromAccount;

    private String toAccount;

    private Double amount;

    private String status; // SUCCESS / FAILED / PENDING

    private LocalDateTime transactionTime;

    private String remarks; // Optional notes
}

