package com.example.btvn.controller;

import com.example.btvn.model.Dish;
import com.example.btvn.service.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/bai6")
public class PromotionController {
    @Autowired
    private PromotionService promotionService;

    @GetMapping("/promotions")
    public String showPromotionPage(Model model) {
        List<Dish> promotionDishes = promotionService.getPromotionDishes();

        model.addAttribute("dishes", promotionDishes);
        model.addAttribute("hasPromotions", promotionService.hasPromotions());
        model.addAttribute("pageTitle", "Thực đơn ưu đãi");

        return "promotion-list";
    }



}
