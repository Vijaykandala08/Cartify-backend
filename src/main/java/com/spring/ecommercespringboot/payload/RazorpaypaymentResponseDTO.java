package com.spring.ecommercespringboot.payload;

import lombok.Data;

@Data
public class RazorpaypaymentResponseDTO {
    private String id;
    private String status;
    private Long amount;
    private String currency;
    private String receipt;
}
