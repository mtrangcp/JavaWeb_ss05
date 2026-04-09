package com.example.btvn.controller;

import com.example.btvn.model.Dish;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/menu")
public class MenuController {
    private List<Dish> getDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1, "Phở bò Hà Nội", 65000, true));
        dishes.add(new Dish(2, "Bún chả Hà Nội", 55000, false));
        dishes.add(new Dish(3, "Cơm tấm Sài Gòn", 45000, true));
        dishes.add(new Dish(4, "Bánh mì thịt", 25000, false));
        dishes.add(new Dish(5, "Gỏi cuốn tôm thịt", 35000, true));
        dishes.add(new Dish(6, "Chả giò chiên giòn", 30000, true));
        return dishes;
    }

    @GetMapping
    public String listMenu(Model model) {
        List<Dish> dishes = getDishes();
        model.addAttribute("dishes", dishes);
        model.addAttribute("totalDishes", dishes.size());
        return "menu/list";
    }

    @GetMapping("/detail/{id}")
    public String dishDetail(@PathVariable("id") int id, Model model) {

        Dish dish = getDishes().stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);

        if (dish == null) {
            // Nếu không tìm thấy, trả về trang lỗi hoặc redirect
            model.addAttribute("error", "Không tìm thấy món ăn với ID: " + id);
            return "error/404";
        }

        model.addAttribute("dish", dish);
        return "menu/detail";
    }

    @GetMapping("/search")
    public String searchMenu(String keyword, Model model) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return "redirect:/menu";
        }

        List<Dish> allDishes = getDishes();
        List<Dish> searchResults = allDishes.stream()
                .filter(dish -> dish.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();

        model.addAttribute("dishes", searchResults);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalDishes", searchResults.size());
        return "menu/list";
    }


}
