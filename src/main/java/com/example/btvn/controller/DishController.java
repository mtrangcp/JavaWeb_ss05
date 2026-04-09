package com.example.btvn.controller;

import com.example.btvn.model.Dish;
import com.example.btvn.service.DishService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping({"/", "/bai2"})
public class DishController {
    @Autowired
    private DishService dishService;

    @GetMapping("/dishes")
    public String showDishList(Model model) {
        List<Dish> dishes = dishService.getDishList();
        model.addAttribute("dishes", dishes);
        return "dish-list";
    }




}
