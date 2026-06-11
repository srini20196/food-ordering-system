package com.foodie.food_ordering_system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FoodController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Food Ordering System123";
    }

    @GetMapping("/offers")
    public String offers() {
        return "Special Offer: Buy 1 Get 1 Free on Pizzas!";
    }
}