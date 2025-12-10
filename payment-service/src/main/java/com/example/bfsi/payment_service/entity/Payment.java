package com.example.bfsi.payment_service.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromAccount;  // payer account number

    private String toAccount;    // payee account number

    private Double amount;

    private String paymentType;  // NEFT / UPI / CARD

    private String status;       // SUCCESS / FAILED / PENDING

    private LocalDateTime transactionTime;
}
