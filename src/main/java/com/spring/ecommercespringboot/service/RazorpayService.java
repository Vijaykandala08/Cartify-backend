package com.spring.ecommercespringboot.service;

import com.spring.ecommercespringboot.payload.RazorpaymentDTO;
import com.spring.ecommercespringboot.payload.RazorpaypaymentResponseDTO;

public interface RazorpayService {

    RazorpaypaymentResponseDTO createOrder(RazorpaymentDTO razorpaymentDTO) throws Exception;
}
