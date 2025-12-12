package com.creator_veera.mealmaster.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FavoriteResponse {
    private String id;
    private String recipeId;
    private String title;
    private String imageUrl;
}
