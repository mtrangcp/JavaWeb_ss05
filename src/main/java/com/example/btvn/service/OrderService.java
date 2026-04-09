package com.example.btvn.service;

import com.example.btvn.model.Order;
import com.example.btvn.model.dto.OrderRequestDTO;


public interface OrderService {
    Order createOrder(OrderRequestDTO request);
    Order getOrder(String orderId);
    int calculateSubtotal(Order order);
    int calculateTax(int subtotal);
    int calculateServiceFee(int subtotal);
    int calculateTotal(int subtotal, int tax, int serviceFee);
}
