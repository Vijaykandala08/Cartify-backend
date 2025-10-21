package com.spring.ecommercespringboot.service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.spring.ecommercespringboot.payload.RazorpaymentDTO;
import com.spring.ecommercespringboot.payload.RazorpaypaymentResponseDTO;
import jakarta.annotation.PostConstruct;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorpayServiceImpl implements RazorpayService {

    @Value("${razorpay.key_id}")
    private String razorpayKeyId;

    @Value("${razorpay.key_secret}")
    private String razorpayKeySecret;

    private RazorpayClient client;

    @PostConstruct
    public void init() throws Exception{
        client = new RazorpayClient(razorpayKeyId,razorpayKeySecret);
    }

    @Override
    public RazorpaypaymentResponseDTO createOrder(RazorpaymentDTO razorpaymentDTO) throws Exception {
        JSONObject options = new JSONObject();
        options.put("amount", razorpaymentDTO.getAmount() * 100);
        options.put("currency", razorpaymentDTO.getCurrency());
        options.put("receipt", razorpaymentDTO.getReceipt());
        options.put("payment_capture",1);

        Order order = client.orders.create(options);

        RazorpaypaymentResponseDTO responseDTO = new RazorpaypaymentResponseDTO();
        responseDTO.setId(order.get("id").toString());
        responseDTO.setStatus(order.get("status").toString());
        responseDTO.setAmount(((Number)order.get("amount")).longValue());
        responseDTO.setCurrency(order.get("currency").toString());
        responseDTO.setReceipt(order.get("receipt").toString());

        return responseDTO;



    }

}
