package com.creator_veera.mealmaster.entity;

import jakarta.persistence.*;


import java.util.List;

@Table(name = "recipes")
@Entity
public class Recipe {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private String instructions;
    private List<String> ingredients;
}
