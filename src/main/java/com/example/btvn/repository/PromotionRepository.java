package com.example.btvn.repository;

import com.example.btvn.model.Dish;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PromotionRepository {
    public List<Dish> getPromotionDishes() {
        List<Dish> dishes = new ArrayList<>();

        dishes.add(new Dish(1, "Phở bò đặc biệt", 75000, 25, "Nước dùng đậm đà, thịt bò mềm"));
        dishes.add(new Dish(2, "Bún chả Hà Nội", 65000, 15, "Chả nướng thơm lừng"));
        dishes.add(new Dish(3, "Nem rán Hải Phòng", 45000, 30, "Giòn tan, nhân thịt cua"));
        dishes.add(new Dish(4, "Cơm chiên Dương Châu", 55000, 10, "Thập cẩm tôm thịt"));
        dishes.add(new Dish(5, "Lẩu Thái hải sản", 250000, 22, "Chua cay đậm đà, hải sản tươi"));
        dishes.add(new Dish(6, "Sữa chua trân châu", 25000, 5, "Sữa chua Hà Nội"));

        return dishes;
    }



}
