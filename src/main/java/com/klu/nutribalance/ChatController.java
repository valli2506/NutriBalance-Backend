package com.klu.nutribalance;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @GetMapping("/ask")
    public String chat(@RequestParam String msg) {

        msg = msg.toLowerCase();

        if (msg.contains("diet")) {
            return "Eat balanced meals with protein, carbs, and fiber.";
        } 
        else if (msg.contains("water")) {
            return "Drink at least 2-3 liters daily 💧";
        } 
        else {
            return "Stay healthy 😊";
        }
    }
}