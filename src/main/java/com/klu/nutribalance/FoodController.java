package com.klu.nutribalance;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/food")
public class FoodController {

    private final FoodRepository foodRepository;

    public FoodController(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    @PostMapping("/add")
    public String addFood(@RequestBody Food food) {
        foodRepository.save(food);
        return "Food saved ✅";
    }

    @GetMapping("/user/{username}")
    public List<Food> getUserFoods(@PathVariable String username) {
        return foodRepository.findByUsername(username);
    }
}