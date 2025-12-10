package com.example.bfsi.payment_service.client;
import com.example.bfsi.payment_service.dto.CustomerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "customer-service")
public interface CustomerClient {

    @GetMapping("/customer/all")
    List<CustomerDTO> getAllCustomers();

    @GetMapping("/customer/fullname/{fullName}")
    CustomerDTO getCustomerByFullName(@PathVariable String fullName);
}
