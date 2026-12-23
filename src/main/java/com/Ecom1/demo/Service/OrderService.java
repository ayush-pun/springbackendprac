package com.Ecom1.demo.Service;

import com.Ecom1.demo.Model.Order;
import com.Ecom1.demo.Model.OrderItem;
import com.Ecom1.demo.Model.Product1;
import com.Ecom1.demo.Model.dto.OrderItemRequest;
import com.Ecom1.demo.Model.dto.OrderRequest;
import com.Ecom1.demo.Model.dto.OrderResponse;
import com.Ecom1.demo.Repo.OrderRepo;
import com.Ecom1.demo.Repo.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class OrderService {
    private ProductRepo productRepo;
    private OrderRepo orderRepo;

    public OrderResponse placeOrder(OrderRequest orderRequest){

        Order order = new Order();
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setOrderId(UUID.randomUUID().toString());
        order.setOrderDate(LocalDate.from(LocalDateTime.now()));
        order.setStatus("PENDING");

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = 0;

        for(OrderItemRequest OItems : orderRequest.items()){
            OrderItem orderItem = new OrderItem();
            Product1 product1 = productRepo
                    .findById(OItems.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            orderItem.setProduct1(product1);
            orderItem.setQuantity(OItems.quantity());
            orderItem.setPrice(product1.getPrice());

            orderItem.setOrder(order);

            orderItems.add(orderItem);

            totalAmount = product1.getPrice().multiply(BigDecimal.valueOf(OItems.quantity()));
        }

        order.setOrderItems(orderItems);

        Order savedOrder = orderRepo.save(order);




    }
}
