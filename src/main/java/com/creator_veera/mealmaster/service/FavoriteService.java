package com.creator_veera.mealmaster.service;

import com.creator_veera.mealmaster.dto.FavoriteRequest;
import com.creator_veera.mealmaster.dto.FavoriteResponse;
import com.creator_veera.mealmaster.entity.Favorite;
import com.creator_veera.mealmaster.repository.FavoriteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    private final FavoriteRepository repo;

    public FavoriteService(FavoriteRepository repo) {
        this.repo = repo;
    }

    public FavoriteResponse addFavorite(String userId, FavoriteRequest req) {

        if (repo.existsByUserIdAndRecipeId(userId, req.getRecipeId())) {
            throw new RuntimeException("Recipe already in favorites.");
        }

        Favorite fav = new Favorite();
        fav.setUserId(userId);
        fav.setRecipeId(req.getRecipeId());
        fav.setTitle(req.getTitle());
        fav.setImageUrl(req.getImageUrl());

        Favorite saved = repo.save(fav);

        return new FavoriteResponse(
                saved.getId(),
                saved.getRecipeId(),
                saved.getTitle(),
                saved.getImageUrl()
        );
    }

    public List<FavoriteResponse> getFavorites(String userId) {
        return repo.findByUserId(userId)
                .stream()
                .map(f -> new FavoriteResponse(
                        f.getId(),
                        f.getRecipeId(),
                        f.getTitle(),
                        f.getImageUrl()
                ))
                .toList();
    }

    public void removeFavorite(String userId, String recipeId) {
        repo.deleteByUserIdAndRecipeId(userId, recipeId);
    }
}