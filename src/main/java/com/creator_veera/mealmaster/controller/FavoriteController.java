package com.creator_veera.mealmaster.controller;


import com.creator_veera.mealmaster.dto.FavoriteRequest;
import com.creator_veera.mealmaster.dto.FavoriteResponse;
import com.creator_veera.mealmaster.service.FavoriteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/favorites")
public class FavoriteController {

    private final FavoriteService service;

    public FavoriteController(FavoriteService service) {
        this.service = service;
    }

    @PostMapping
    public FavoriteResponse add(@RequestAttribute("userId") String userId,
                                @RequestBody FavoriteRequest req) {
        return service.addFavorite(userId, req);
    }

    @GetMapping
    public List<FavoriteResponse> list(@RequestAttribute("userId") String userId) {
        return service.getFavorites(userId);
    }

    @DeleteMapping("/{recipeId}")
    public void remove(@RequestAttribute("userId") String userId,
                       @PathVariable String recipeId) {
        service.removeFavorite(userId, recipeId);
    }
}