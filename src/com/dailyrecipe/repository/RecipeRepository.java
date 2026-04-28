package com.dailyrecipe.repository;

import com.dailyrecipe.database.DatabaseService;
import com.dailyrecipe.model.Dish;
import com.dailyrecipe.model.Ingredient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecipeRepository {
    public List<Dish> findAllDishes() {
        List<Dish> recipes = new ArrayList<>();
        String mysql = "select id,name from recipes";
        try (Connection connection = DatabaseService.getConnection();
             PreparedStatement ps = connection.prepareStatement(mysql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Dish dish = new Dish();
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                recipes.add(dish);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return recipes;
    }

    public String viewInstructions(int id) {
        String instructions = "";
        String mysql = "select instructions from recipes where id=?";
        try (Connection connection = DatabaseService.getConnection();
             PreparedStatement ps = connection.prepareStatement(mysql)) {
            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    instructions = rs.getString("instructions");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return instructions;
    }

    public void addRecipe(String name, ArrayList<String> ingredients, String instruction) {
        String recipeSql = "insert into recipes(name,instructions) values(?,?)";
        String ingredientSql = "insert into ingredients(name) values(?)";
        String relationSql = "insert into recipe_ingredients(recipe_id,ingredient_id) values(?,?)";
        try (Connection connection = DatabaseService.getConnection();
             PreparedStatement recipePs = connection.prepareStatement(recipeSql, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement ingredientPs = connection.prepareStatement(ingredientSql, Statement.RETURN_GENERATED_KEYS);
             PreparedStatement relationPs = connection.prepareStatement(relationSql)) {
            recipePs.setString(1, name);
            recipePs.setString(2, instruction);
            recipePs.executeUpdate();
            ResultSet rs = recipePs.getGeneratedKeys();
            int recipeId = 0;
            if (rs.next()) {
                recipeId = rs.getInt(1);
            }
            for (int i = 0; i < ingredients.size(); i++) {
                int ingredientId = getIngredientId(connection, ingredients.get(i).toLowerCase());
                if (ingredientId == -1) {
                    ingredientPs.setString(1, ingredients.get(i).toLowerCase());
                    ingredientPs.executeUpdate();
                    ResultSet ingKeys = ingredientPs.getGeneratedKeys();
                    if (ingKeys.next()) {
                        ingredientId = ingKeys.getInt(1);
                    }
                }
                relationPs.setInt(1, recipeId);
                relationPs.setInt(2, ingredientId);
                relationPs.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Integer getIngredientId(Connection connection, String name) {
        String mysql = "select id from ingredients where name=?";
        try (PreparedStatement ps = connection.prepareStatement(mysql)){
            ps.setString(1, name);
            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public List<Ingredient> getIngredientsByRecipeId(int recipeId) {
        List<Ingredient> ingredients = new ArrayList<>();
        String mysql = "select i.id ,i.name from ingredients i join recipe_ingredients ri on i.id=ri.ingredient_id where ri.recipe_id=?";
        try (Connection connection = DatabaseService.getConnection();
             PreparedStatement ps = connection.prepareStatement(mysql)) {
            ps.setInt(1, recipeId);
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    Ingredient ingredient = new Ingredient();
                    ingredient.setId(rs.getInt("id"));
                    ingredient.setName(rs.getString("name"));
                    ingredients.add(ingredient);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ingredients;
    }

    public Dish getRandomRecipe(){
        String mysql= "select id,name,instructions from recipes order by rand() limit 1";
        Dish dish=new Dish();
        try(Connection connection=DatabaseService.getConnection();
            PreparedStatement ps=connection.prepareStatement(mysql) ){
            ResultSet rs=ps.executeQuery();
            if (rs.next()) {
                dish.setId(rs.getInt("id"));
                dish.setName(rs.getString("name"));
                dish.setInstructions(rs.getString("instructions"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return dish;
    }
}
