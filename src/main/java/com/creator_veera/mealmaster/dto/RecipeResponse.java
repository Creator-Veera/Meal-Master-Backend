package com.creator_veera.mealmaster.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
@Data
@AllArgsConstructor
public class RecipeResponse {
    private String id;
    private String title;
    private String description;
    private String imageUrl;
    private String instructions;
    private List<String> ingredients;
}
