package com.example.bfsi.payment_service.client;

import com.example.bfsi.payment_service.dto.LedgerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "ledger-service")
public interface LedgerClient {

    @PostMapping("/ledger")
    LedgerDTO createLedgerEntry(LedgerDTO ledgerDTO);
}
