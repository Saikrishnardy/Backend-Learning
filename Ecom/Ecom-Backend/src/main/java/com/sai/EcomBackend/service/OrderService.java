package com.sai.EcomBackend.service;

import com.sai.EcomBackend.model.Order;
import com.sai.EcomBackend.model.OrderItem;
import com.sai.EcomBackend.model.Product;
import com.sai.EcomBackend.model.dto.OrderItemRequest;
import com.sai.EcomBackend.model.dto.OrderItemResponse;
import com.sai.EcomBackend.model.dto.OrderRequest;
import com.sai.EcomBackend.model.dto.OrderResponse;
import com.sai.EcomBackend.repo.OrderRepo;
import com.sai.EcomBackend.repo.ProductRepo;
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
    ProductRepo productRepo;
    @Autowired
    OrderRepo orderRepo;

    @Transactional
    public OrderResponse placeOrder(OrderRequest request) {
        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().toUpperCase();
        // String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(request.customerName());
        order.setEmail(request.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemRequest itemRequest : request.items()) {
            Product product = productRepo.findById(itemRequest.productId())
                    .orElseThrow(() -> new RuntimeException("Product Not Found"));
            if (itemRequest.quantity() <= 0) {
                throw new RuntimeException("Invalid order quantity");
            }

            if (!product.isProductAvailable()) {
                throw new RuntimeException("Product is unavailable");
            }

            if (product.getStockQuantity() < itemRequest.quantity()) {
                throw new RuntimeException(
                        "Insufficient stock for " + product.getName()
                );
            }
            product.setStockQuantity(product.getStockQuantity() - itemRequest.quantity());
            productRepo.save(product);
            OrderItem orderItem = OrderItem.builder().product(product)
                    .quantity(itemRequest.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemRequest.quantity())))
                    .order(order)
                    .build();
            orderItems.add(orderItem);

        }
        order.setOrderItems(orderItems);
        Order savedOrder = orderRepo.save(order);
        List<OrderItemResponse> itemResponses = new ArrayList<>();

        for (OrderItem item : savedOrder.getOrderItems()) {

            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()
            );

            itemResponses.add(orderItemResponse);
        }

        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses
        );

        return orderResponse;


    }
    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepo.findAll();
        List<OrderResponse> orderResponses = new ArrayList<>();
        for (Order order : orders) {
            List<OrderItemResponse> itemResponses = new ArrayList<>();
            for (OrderItem orderItem : order.getOrderItems()) {
                OrderItemResponse orderItemResponse = new OrderItemResponse(orderItem.getProduct().getName(),orderItem.getQuantity(),orderItem.getTotalPrice());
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


