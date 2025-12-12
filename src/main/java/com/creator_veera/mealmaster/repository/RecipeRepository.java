package com.creator_veera.mealmaster.repository;

import com.creator_veera.mealmaster.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RecipeRepository extends JpaRepository<Recipe,String> {
}
