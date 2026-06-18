package com.fireandfantasy.api.recipe;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    private final RecipeRepository recipeRepository;

    public RecipeService(RecipeRepository recipeRepository){
        this.recipeRepository = recipeRepository;
    }

    public List<Recipe> getAllRecipes(){
        return recipeRepository.findAll();
    }

    public Recipe createRecipe(CreateRecipeRequest request){
        Recipe recipe = new Recipe(
                request.title(),
                request.slug(),
                request.world(),
                request.content(),
                request.imageUrl()
        );

        return recipeRepository.save(recipe);
    }
}
