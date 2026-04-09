package com.example.btvn.service;

import com.example.btvn.model.Dish;
import com.example.btvn.model.Order;
import com.example.btvn.model.OrderItem;
import com.example.btvn.model.dto.OrderRequestDTO;
import com.example.btvn.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private static final double TAX_RATE = 0.08;      // 8% VAT
    private static final double SERVICE_FEE_RATE = 0.05; // 5% service fee

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public Order createOrder(OrderRequestDTO request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setNote(request.getNote());

        // Tạo danh sách món từ request
        List<OrderItem> items = new ArrayList<>();
        for (OrderRequestDTO.OrderItemRequest itemReq : request.getItems()) {
            Dish dish = findDishById(itemReq.getDishId());
            if (dish != null && dish.isAvailable()) {
                OrderItem item = new OrderItem(dish, itemReq.getQuantity());
                items.add(item);
            }
        }
        order.setItems(items);

        // TẤT CẢ TÍNH TOÁN ĐỀU Ở SERVICE - DUMB VIEW
        int subtotal = calculateSubtotal(order);
        int tax = calculateTax(subtotal);
        int serviceFee = calculateServiceFee(subtotal);
        int total = calculateTotal(subtotal, tax, serviceFee);

        order.setSubtotal(subtotal);
        order.setTax(tax);
        order.setServiceFee(serviceFee);
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    @Override
    public Order getOrder(String orderId) {
        return orderRepository.findByOrderIdOrThrow(orderId);
    }

    @Override
    public int calculateSubtotal(Order order) {
        return order.getItems().stream()
                .mapToInt(item -> item.getDish().getPrice() * item.getQuantity())
                .sum();
    }

    @Override
    public int calculateTax(int subtotal) {
        return (int) Math.round(subtotal * TAX_RATE);
    }

    @Override
    public int calculateServiceFee(int subtotal) {
        return (int) Math.round(subtotal * SERVICE_FEE_RATE);
    }

    @Override
    public int calculateTotal(int subtotal, int tax, int serviceFee) {
        return subtotal + tax + serviceFee;
    }

    private Dish findDishById(int id) {
        return Dish.getMockDishes().stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }

}
