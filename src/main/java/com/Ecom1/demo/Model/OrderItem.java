package com.Ecom1.demo.Model;

import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;

public class OrderItem {
    private int id;

    @ManyToOne
    private Product1 product1;
    private int quantity;
    private BigDecimal price;
    private BigDecimal totalPrice;

    @ManyToOne
    private Order order;
}
