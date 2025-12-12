package com.creator_veera.mealmaster.dto;

import lombok.Data;

import java.util.List;
@Data
public class RecipeRequest {
    private String title;
    private String description;
    private String imageUrl;
    private String instructions;
    private List<String> ingredients;

}
