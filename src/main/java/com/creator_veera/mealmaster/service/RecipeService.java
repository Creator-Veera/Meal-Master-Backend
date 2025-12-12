package com.creator_veera.mealmaster.service;

import com.creator_veera.mealmaster.dto.RecipeResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://www.themealdb.com/api/json/v1/1")
            .build();

    // Fetch recipe by ID (used when viewing favorite)
    public RecipeResponse getRecipeById(String id) {

        Map response = webClient.get()
                .uri("/lookup.php?i=" + id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List meals = (List) response.get("meals");

        if (meals == null || meals.isEmpty()) return null;

        Map meal = (Map) meals.get(0);

        return new RecipeResponse(
                (String) meal.get("idMeal"),
                (String) meal.get("strMeal"),
                (String) meal.get("strCategory"),
                (String) meal.get("strMealThumb"),
                (String) meal.get("strInstructions"),
                extractIngredients(meal)
        );
    }

    // Search by name
    public List<RecipeResponse> searchRecipes(String query) {

        Map response = webClient.get()
                .uri("/search.php?s=" + query)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List<Map> meals = (List<Map>) response.get("meals");
        if (meals == null) return List.of();

        return meals.stream()
                .map(this::mapToRecipeResponse)
                .toList();
    }

    // Get random recipe
    public RecipeResponse getRandomRecipe() {

        Map response = webClient.get()
                .uri("/random.php")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        List<Map> meals = (List<Map>) response.get("meals");
        if (meals == null || meals.isEmpty()) return null;

        return mapToRecipeResponse(meals.get(0));
    }

    // Helper: map JSON → RecipeResponse
    private RecipeResponse mapToRecipeResponse(Map meal) {
        return new RecipeResponse(
                (String) meal.get("idMeal"),
                (String) meal.get("strMeal"),
                (String) meal.get("strCategory"),
                (String) meal.get("strMealThumb"),
                (String) meal.get("strInstructions"),
                extractIngredients(meal)
        );
    }

    // Extract ingredients list from TheMealDB's 20 fields
    private List<String> extractIngredients(Map meal) {
        return java.util.stream.IntStream.rangeClosed(1, 20)
                .mapToObj(i -> (String) meal.get("strIngredient" + i))
                .filter(ing -> ing != null && !ing.isBlank())
                .toList();
    }
}