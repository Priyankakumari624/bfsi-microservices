package com.example.bfsi.payment_service.controller;

import com.example.bfsi.payment_service.client.CustomerClient;
import com.example.bfsi.payment_service.client.LedgerClient;
import com.example.bfsi.payment_service.dto.CustomerDTO;
import com.example.bfsi.payment_service.dto.LedgerDTO;
import com.example.bfsi.payment_service.entity.Payment;
import com.example.bfsi.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final LedgerClient ledgerClient;
    private final CustomerClient customerClient;

    // Get all payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public Payment getPaymentById(@PathVariable Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));
    }
// Make a payment (PENDING initially)
    @PostMapping("/make")
    public ResponseEntity<Payment> makePayment(@RequestBody LedgerDTO ledgerDTO) {

        // Fetch sender and receiver by full name
        CustomerDTO sender = customerClient.getCustomerByFullName(ledgerDTO.getFromAccount());
        CustomerDTO receiver = customerClient.getCustomerByFullName(ledgerDTO.getToAccount());

        if (sender == null) return ResponseEntity.badRequest().body(null);
        if (receiver == null) return ResponseEntity.badRequest().body(null);

        // Create Payment (status = PENDING)
        Payment payment = Payment.builder()
                .fromAccount(sender.getFullName())
                .toAccount(receiver.getFullName())
                .amount(ledgerDTO.getAmount())
                .status("PENDING")
                .transactionTime(LocalDateTime.now())
                .build();
        Payment savedPayment = paymentRepository.save(payment);

        // Create corresponding ledger entry
        LedgerDTO ledgerEntry = LedgerDTO.builder()
                .transactionId(savedPayment.getId().toString())
                .fromAccount(sender.getFullName())
                .toAccount(receiver.getFullName())
                .amount(savedPayment.getAmount())
                .status(savedPayment.getStatus()) // PENDING
                .transactionTime(savedPayment.getTransactionTime())
                .remarks("Payment recorded")
                .build();
        ledgerClient.createLedgerEntry(ledgerEntry);

        return ResponseEntity.ok(savedPayment);
    }

    // Update payment status (e.g., PENDING → SUCCESS)
    @PutMapping("/{id}/status")
    public ResponseEntity<Payment> updatePaymentStatus(@PathVariable Long id, @RequestParam String status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found with id " + id));

        payment.setStatus(status);
        Payment updatedPayment = paymentRepository.save(payment);

        // Update corresponding ledger entry as well
        LedgerDTO ledgerUpdate = LedgerDTO.builder()
                .transactionId(updatedPayment.getId().toString())
                .fromAccount(updatedPayment.getFromAccount())
                .toAccount(updatedPayment.getToAccount())
                .amount(updatedPayment.getAmount())
                .status(updatedPayment.getStatus())
                .transactionTime(updatedPayment.getTransactionTime())
                .remarks("Payment status updated")
                .build();
        ledgerClient.createLedgerEntry(ledgerUpdate);

        return ResponseEntity.ok(updatedPayment);
    }
}
