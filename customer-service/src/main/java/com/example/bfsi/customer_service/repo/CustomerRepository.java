package com.example.bfsi.customer_service.repo;

import com.example.bfsi.customer_service.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Optional: add method to find by email
    Optional<Customer> findByFullName(String fullname);
    Optional<Customer> findByUserId(Long userId);

}


