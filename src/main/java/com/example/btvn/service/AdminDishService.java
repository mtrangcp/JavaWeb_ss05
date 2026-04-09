package com.example.btvn.service;

import com.example.btvn.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminDishService {
    private static List<Dish> dishList = new ArrayList<>();

    static {
        dishList.add(new Dish(1, "Phở bò", 50000, true));
        dishList.add(new Dish(2, "Bún chả", 45000, false));
        dishList.add(new Dish(3, "Nem rán", 30000, true));
        dishList.add(new Dish(4, "Chả cá", 70000, false));
    }

    public List<Dish> findAll() {
        return dishList;
    }

    public Dish findById(int id) {
        Optional<Dish> dish = dishList.stream()
                .filter(d -> d.getId() == id)
                .findFirst();
        return dish.orElse(null);
    }

    public void update(Dish updatedDish) {
        for (int i = 0; i < dishList.size(); i++) {
            if (dishList.get(i).getId() == updatedDish.getId()) {
                dishList.set(i, updatedDish);
                break;
            }
        }
    }



}
