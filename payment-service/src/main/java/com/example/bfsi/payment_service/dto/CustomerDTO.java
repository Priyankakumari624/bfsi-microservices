package com.example.bfsi.payment_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private String address;
    private String kycStatus;
}
