package com.example.bfsi.customer_service.controller;

import com.example.bfsi.customer_service.entity.Customer;
import com.example.bfsi.customer_service.repo.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerRepository customerRepository;

    // Get all customers
    @GetMapping("/all")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    @GetMapping("/fullname/{fullName}")
    public Customer getCustomerByFullName(@PathVariable String fullName) {
        return customerRepository.findByFullName(fullName)
                .orElseThrow(() -> new RuntimeException("Customer not found with fullName " + fullName));
    }


    // Get customer by ID
    @GetMapping("/by-user-id/{userId}")
    public Customer getCustomerByUserId(@PathVariable Long userId) {
        return customerRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Customer not found for userId " + userId));
    }

    // Create new customer
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerRepository.save(customer);
    }

    // Update customer
    @PutMapping("/{id}")
    public Customer updateCustomer(@PathVariable Long id, @RequestBody Customer updatedCustomer) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));

        customer.setFullName(updatedCustomer.getFullName());
        customer.setEmail(updatedCustomer.getEmail());
        customer.setPhone(updatedCustomer.getPhone());
        customer.setAddress(updatedCustomer.getAddress());
        customer.setKycStatus(updatedCustomer.getKycStatus());

        return customerRepository.save(customer);
    }

    // Delete customer
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerRepository.deleteById(id);
        return "Customer with id " + id + " deleted successfully!";
    }
}
