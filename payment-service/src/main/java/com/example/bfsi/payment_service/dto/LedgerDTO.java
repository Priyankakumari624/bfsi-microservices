package com.example.bfsi.payment_service.dto;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LedgerDTO {
    private String transactionId;
    private String fromAccount;
    private String toAccount;
    private Double amount;
    private String status;
    private LocalDateTime transactionTime;
    private String remarks;
}

