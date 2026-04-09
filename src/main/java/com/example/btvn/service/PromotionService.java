package com.example.btvn.service;

import com.example.btvn.model.Dish;

import java.util.List;

public interface PromotionService {
    List<Dish> getPromotionDishes();
    boolean hasPromotions();
}
