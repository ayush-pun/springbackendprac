package com.Ecom1.demo.Model.dto;

public record OrderItemRequest(
        Long productId,
        int quantity
) {
}
