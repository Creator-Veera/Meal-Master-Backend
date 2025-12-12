package com.creator_veera.mealmaster.dto;

import lombok.Data;

@Data
public class FavoriteRequest {
    private String recipeId;
    private String title;
    private String imageUrl;
}
