package com.klu.nutribalance;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/diet")
public class DietController {

    @GetMapping("/plan")
    public List<String> getDietPlan() {
        return Arrays.asList(
            "Breakfast: Oats + Milk",
            "Lunch: Rice + Dal + Vegetables",
            "Dinner: Roti + Paneer",
            "Snacks: Fruits"
        );
    }
}