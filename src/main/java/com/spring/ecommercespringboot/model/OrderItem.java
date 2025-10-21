package com.spring.ecommercespringboot.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="order_items")
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderItemId;

    @ManyToOne
    @JoinColumn(name="product_Id")
    private Product product;

    @ManyToOne
    @JoinColumn(name="order_id")
    private Order order;
    private Integer quantity;
    private double discount;
    private double orderedProductPrice; // final price after applying the Discount



}
