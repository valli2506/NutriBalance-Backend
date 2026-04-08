package com.klu.nutribalance;

import jakarta.persistence.*;

@Entity
public class Food {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int calories;
    private int protein;
    private int carbs;
    private String date;

    // 🔥 LINK TO USER
    private String username;

    public Food() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCalories() { return calories; }
    public void setCalories(int calories) { this.calories = calories; }

    public int getProtein() { return protein; }
    public void setProtein(int protein) { this.protein = protein; }

    public int getCarbs() { return carbs; }
    public void setCarbs(int carbs) { this.carbs = carbs; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}