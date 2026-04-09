package com.example.btvn.controller;

import com.example.btvn.model.Dish;
import com.example.btvn.model.Order;
import com.example.btvn.model.dto.OrderRequestDTO;
import com.example.btvn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai5")
public class SmartOrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/order")
    public String showOrderForm(Model model) {

        model.addAttribute("dishes", Dish.getMockDishes());
        model.addAttribute("orderRequest", new OrderRequestDTO());
        return "order-form";
    }

    @PostMapping("/order")
    public String placeOrder(@ModelAttribute OrderRequestDTO orderRequest, Model model) {
        try {
            if (orderRequest.getCustomerName() == null || orderRequest.getCustomerName().trim().isEmpty()) {
                model.addAttribute("error", "Vui lòng nhập tên khách hàng");
                model.addAttribute("dishes", Dish.getMockDishes());
                return "order-form";
            }

            Order order = orderService.createOrder(orderRequest);
            return "redirect:/order/summary?orderId=" + order.getOrderId();
        } catch (Exception e) {
            model.addAttribute("error", "Đặt hàng thất bại: " + e.getMessage());
            model.addAttribute("dishes", Dish.getMockDishes());
            return "order-form";
        }
    }


    @GetMapping("/order/summary")
    public String orderSummary(@RequestParam("orderId") String orderId, Model model) {
        try {
            Order order = orderService.getOrder(orderId);
            model.addAttribute("order", order);
            return "order-summary";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        }
    }


}
