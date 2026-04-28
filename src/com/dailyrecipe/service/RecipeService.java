package com.dailyrecipe.service;

import com.dailyrecipe.model.Dish;
import com.dailyrecipe.model.Ingredient;
import com.dailyrecipe.repository.RecipeRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeService {
    private RecipeRepository recipeRepository = new RecipeRepository();

    public List<Dish> findAllDishes() {
        return recipeRepository.findAllDishes();
    }

    public String viewInstructions(int id) {
        return recipeRepository.viewInstructions(id);
    }

    public void addRecipe(String name, ArrayList<String> ingredients, String instruction) {
        recipeRepository.addRecipe(name, ingredients, instruction);
    }

    public void findMatchingDishes(List<String> userIngredients) {
        List<Dish> allDishes = recipeRepository.findAllDishes();
        StringBuilder exactMatches = new StringBuilder();
        StringBuilder partialMatches = new StringBuilder();
        for (Dish dish : allDishes) {
            List<Ingredient> dishIngredients = recipeRepository.getIngredientsByRecipeId(dish.getId());
            if (dishIngredients.isEmpty()) {
                continue;
            }
            int matchCount = 0;
            for (Ingredient ingredient : dishIngredients) {
                if (userIngredients.contains(ingredient.getName())) {
                    matchCount++;
                }
            }
            if (matchCount == dishIngredients.size()) {
                exactMatches.append(dish.getName()).append("\n");
            } else if (matchCount >= dishIngredients.size() * 0.7) {
                partialMatches.append(dish.getName()).append("\n");
            }
        }
        if (!exactMatches.isEmpty()) {
            System.out.print("You can cook:\n" + exactMatches);
        } else {
            System.out.print("No recipes match your ingredients.\nTry adding more ingredients.\n");
        }
        if (!partialMatches.isEmpty()) {
            System.out.print("\nYou might be able to cook (missing some ingredients):\n" + partialMatches);
        }
    }

    public Dish getRandomRecipe() {
        return recipeRepository.getRandomRecipe();
    }

    public List<Ingredient> getIngredientsByRecipeId(int recipeId){
        return recipeRepository.getIngredientsByRecipeId(recipeId);
    }
}

