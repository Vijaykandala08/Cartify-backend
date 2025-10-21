package com.spring.ecommercespringboot.payload;

import com.spring.ecommercespringboot.model.Address;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RazorpaymentDTO {
    private Integer amount;
    private String currency;
    private String receipt;
    private String email;
    private Address address;
    private String contact;
    private String description;


}
