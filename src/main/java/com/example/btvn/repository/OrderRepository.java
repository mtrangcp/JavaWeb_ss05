package com.example.btvn.repository;

import com.example.btvn.model.Order;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OrderRepository {
    private final Map<String, Order> orderDatabase = new ConcurrentHashMap<>();

    public Order save(Order order) {
        orderDatabase.put(order.getOrderId(), order);
        return order;
    }

    public Order findByOrderId(String orderId) {
        Order order = orderDatabase.get(orderId);
        if (order == null) {
            return null;
        }
        return order;
    }

    public Order findByOrderIdOrThrow(String orderId) throws RuntimeException {
        Order order = orderDatabase.get(orderId);
        if (order == null) {
            throw new RuntimeException("Không tìm thấy đơn hàng với mã: " + orderId);
        }
        return order;
    }

    public Map<String, Order> findAll() {
        return orderDatabase;
    }



}
