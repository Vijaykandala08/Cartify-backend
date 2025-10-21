package com.spring.ecommercespringboot.service;

import com.spring.ecommercespringboot.payload.OrderDTO;
import com.spring.ecommercespringboot.payload.OrderResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public interface OrderService {
    @Transactional
    OrderDTO placeOrder(String emailId, Long addressId, String pgName, String pgPaymentId, String pgStatus, String pgResponseMessage, String paymentMethod);

    OrderResponse getAllOrders(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    OrderDTO updateOrder( Long orderId, String status);

    OrderResponse getAllSellerOrders(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
}
