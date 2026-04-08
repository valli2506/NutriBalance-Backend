package com.klu.nutribalance;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = userRepository.findByUsername(user.getUsername());

        if (existingUser == null) {
            return "User not found ❌";
        }

        if (!existingUser.getPassword().equals(user.getPassword())) {
            return "Wrong password ❌";
        }

        return "Login successful ✅";
    }
}