package com.example.bfsi.payment_service.repository;

import com.example.bfsi.payment_service.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    // Optional: add custom query methods if needed
}