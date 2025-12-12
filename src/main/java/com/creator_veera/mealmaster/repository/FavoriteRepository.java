package com.creator_veera.mealmaster.repository;

import com.creator_veera.mealmaster.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, String> {
    Optional<Favorite> findByUserId(String userId);
    boolean existsByUserIdAndRecipeId(String userId, String recipeId);
    void deleteByUserIdAndRecipeId(String userId, String recipeId);
}
