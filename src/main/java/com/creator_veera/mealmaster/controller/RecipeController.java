package com.creator_veera.mealmaster.controller;

import com.creator_veera.mealmaster.service.RecipeService;
import com.creator_veera.mealmaster.dto.RecipeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
@CrossOrigin
public class RecipeController {

    private final RecipeService recipeService;

    // GET /api/recipes/search?query=chicken
    @GetMapping("/search")
    public List<RecipeResponse> searchRecipes(@RequestParam String query) {
        return recipeService.searchRecipes(query);
    }

    // GET /api/recipes/{id}
    @GetMapping("/{id}")
    public RecipeResponse getRecipeById(@PathVariable String id) {
        return recipeService.getRecipeById(id);
    }

    // GET /api/recipes/random
    @GetMapping("/random")
    public RecipeResponse getRandomRecipe() {
        return recipeService.getRandomRecipe();
    }
}