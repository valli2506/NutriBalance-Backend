package com.klu.nutribalance;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        // 🔥 check username
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Username already exists ❌";
        }

        // 🔥 save user
        userRepository.save(user);

        return "User registered successfully ✅";
    }
}