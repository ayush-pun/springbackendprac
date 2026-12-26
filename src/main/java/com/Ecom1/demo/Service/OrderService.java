package com.Ecom1.demo.Service;

import com.Ecom1.demo.Model.Order;
import com.Ecom1.demo.Model.OrderItem;
import com.Ecom1.demo.Model.Product1;
import com.Ecom1.demo.Model.dto.OrderItemRequest;
import com.Ecom1.demo.Model.dto.OrderItemResponse;
import com.Ecom1.demo.Model.dto.OrderRequest;
import com.Ecom1.demo.Model.dto.OrderResponse;
import com.Ecom1.demo.Repo.OrderRepo;
import com.Ecom1.demo.Repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private OrderRepo orderRepo;

    @Transactional
    public OrderResponse placeOrder(OrderRequest orderRequest){

        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomerName(orderRequest.customerName());
        order.setEmail(orderRequest.email());
        order.setStatus("PENDING");
        order.setOrderDate(LocalDate.now());


        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.valueOf(0);

        for(OrderItemRequest OItems : orderRequest.items()){
            OrderItem orderItem = new OrderItem();
            Product1 product1 = productRepo
                    .findById(OItems.productId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            orderItem.setProduct1(product1);
            orderItem.setQuantity(OItems.quantity());
            orderItem.setPrice(product1.getPrice());

            BigDecimal itemTotal = product1.getPrice()
                    .multiply(BigDecimal.valueOf(OItems.quantity()));

            orderItem.setTotalPrice(itemTotal);

            // Accumulate the order's total amount
            totalAmount = totalAmount.add(itemTotal);

            orderItem.setOrder(order);
            orderItems.add(orderItem);

        }
        order.setOrderItems(orderItems);
        for (OrderItem item : orderItems) {
            System.out.println("Product ID before saving: "
                    + item.getProduct1().getId());
        }
        Order savedOrder = orderRepo.save(order);

        for (OrderItem item : savedOrder.getOrderItems()) {
            System.out.println("OrderItem ID: " + item.getId());
            System.out.println("Product ID: " +
                    (item.getProduct1() == null
                            ? "NULL"
                            : item.getProduct1().getId()));
        }

        List<OrderItemResponse> orderItemResponses = new ArrayList<>();
        for(OrderItem item: savedOrder.getOrderItems()){
            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    item.getProduct1().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()
            );
            orderItemResponses.add(orderItemResponse);
        }

        OrderResponse response = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                orderItemResponses
        );

        return response;
    }

    @Transactional
    public List<OrderResponse> getAllProduct(){



        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();

        for(Order order : orders){
            List<OrderItemResponse> itemResponses = new ArrayList<>();

            for(OrderItem orderItem : order.getOrderItems()){
                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        orderItem.getProduct1().getName(),
                        orderItem.getQuantity(),
                        orderItem.getTotalPrice()
                );
                itemResponses.add(orderItemResponse);
            }
            OrderResponse orderResponse = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    itemResponses
            );
            orderResponses.add(orderResponse);
        }
        return orderResponses;


    }
}
