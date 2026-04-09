package com.example.btvn.service;

import com.example.btvn.model.Dish;
import com.example.btvn.repository.PromotionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PromotionServiceImpl implements PromotionService {
    @Autowired
    private PromotionRepository repository;

    @Override
    public List<Dish> getPromotionDishes() {
        return repository.getPromotionDishes();
    }

    @Override
    public boolean hasPromotions() {
        return !repository.getPromotionDishes().isEmpty();
    }
}
