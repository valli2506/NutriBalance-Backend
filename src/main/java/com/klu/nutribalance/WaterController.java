package com.klu.nutribalance;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/water")
public class WaterController {

    private final WaterRepository waterRepository;

    public WaterController(WaterRepository waterRepository) {
        this.waterRepository = waterRepository;
    }

    // ✅ ADD WATER (SAVE TO DB)
    @PostMapping("/add")
    public String addWater(@RequestBody Water water) {
        water.setDate(LocalDate.now().toString());
        waterRepository.save(water);
        return "Water saved ✅";
    }

    // ✅ GET USER WATER
    @GetMapping("/user/{username}")
    public List<Water> getUserWater(@PathVariable String username) {
        return waterRepository.findByUsername(username);
    }
}