package com.example.btvn.model;

import java.util.List;

public class Dish {
    private int id;
    private String name;
    private int price;
    private String description;
    private String category;
    private boolean available;

    public static List<Dish> getMockDishes() {
        return List.of(
                new Dish(1, "Phở bò đặc biệt", 75000, "Nước dùng đậm đà, thịt bò mềm", "Món chính", true),
                new Dish(2, "Bún chả Hà Nội", 65000, "Chả nướng thơm lừng", "Món chính", true),
                new Dish(3, "Nem rán Hải Phòng", 45000, "Giòn tan, nhân thịt cua", "Khai vị", true),
                new Dish(4, "Cơm chiên Dương Châu", 55000, "Thập cẩm tôm thịt", "Món chính", true),
                new Dish(5, "Sữa chua trân châu", 25000, "Sữa chua Hà Nội", "Tráng miệng", true)
        );
    }

    public Dish() {}

    public Dish(int id, String name, int price, String description, String category, boolean available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
