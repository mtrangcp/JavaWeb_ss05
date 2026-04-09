package com.example.btvn.service;

import com.example.btvn.model.Dish;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class DishService {
    public List<Dish> getDishList() {
        return Arrays.asList(
                new Dish(1, "Phở bò", 50000, true),
                new Dish(2, "Bún chả", 45000, false),
                new Dish(3, "Nem rán", 30000, true),
                new Dish(4, "Chả cá", 70000, false)
        );
    }

}
