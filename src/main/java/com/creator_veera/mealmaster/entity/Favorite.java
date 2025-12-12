package com.creator_veera.mealmaster.entity;

import jakarta.persistence.*;
import lombok.Data;



@Data

@Entity
@Table(name = "favorites")
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String title;
    private String userId;
    private String recipeId;
    private String imageUrl;
}
