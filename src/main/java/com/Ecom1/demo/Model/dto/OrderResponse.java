package com.Ecom1.demo.Model.dto;

import org.springframework.http.HttpStatusCode;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String orderId,
        String customerName,
        String email,
        String status,
        LocalDate orderDate,
        List<OrderItemResponse> items
) implements HttpStatusCode {
}
