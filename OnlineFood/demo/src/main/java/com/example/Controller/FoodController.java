package com.example.demo.Controller;

import com.example.demo.Food;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foods")
public class FoodController {

    @GetMapping
    public String getAllFoods() {
        return "Displaying all food items";
    }

    @GetMapping("/{id}")
    public String getFoodById(@PathVariable int id) {
        return "Food ID: " + id;
    }

    @GetMapping("/category")
    public String getFoodByCategory(@RequestParam String category) {
        return "Searching food in category: " + category;
    }

    @PostMapping
    public String addFood(@RequestBody Food food) {
        return "Food added successfully: " + food.getFoodName();
    }

    @PutMapping("/{id}")
    public String updateFood(@PathVariable int id, @RequestBody Food food) {
        return "Food with ID " + id + " updated successfully";
    }

    @DeleteMapping("/{id}")
    public String deleteFood(@PathVariable int id) {
        return "Food with ID " + id + " deleted successfully";
    }
}