package com.dailyrecipe.ui;

import com.dailyrecipe.model.Dish;
import com.dailyrecipe.service.RecipeService;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Ui {
    private final RecipeService recipeService = new RecipeService();
    private final Scanner scanner = new Scanner(System.in);

    public Ui() {
    }

    String first= """
            
                 ██████╗ ███████╗ ██████╗██╗██████╗ ███████╗
                 ██╔══██╗██╔════╝██╔════╝██║██╔══██╗██╔════╝
                 ██████╔╝█████╗  ██║     ██║██████╔╝█████╗
                 ██╔══██╗██╔══╝  ██║     ██║██╔═══╝ ██╔══╝
                 ██║  ██║███████╗╚██████╗██║██║     ███████╗
                 ╚═╝  ╚═╝╚══════╝ ╚═════╝╚═╝╚═╝     ╚══════╝
            """;

    String menu = """
            ============== MENU ==============
            
            1. View all recipes
            2. View recipe details
            3. Find recipes by ingredients
            4. Add new recipe
            5. Suggest random recipe
            6. Exit
            """;

    private void waitForEnter() {
        System.out.println();
        System.out.print("Press ENTER to return to menu...");
        scanner.nextLine();
    }

    public void start() throws InterruptedException {
        System.out.println(first);
        while (true) {
            System.out.println("\n"+menu);
            System.out.print("Select an option (1-6): ");
            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();
                if (choice == 1) {
                    System.out.println("\n=== ALL RECIPES ===\n");
                    List<Dish> dishes = recipeService.findAllDishes();
                    for (int i = 0; i < dishes.size(); i++) {
                        System.out.println((i + 1) + ". " + dishes.get(i).getName());
                    }
                   waitForEnter();
                } else if (choice == 2) {
                    System.out.println("\n=== RECIPE DETAILS ===\n");
                    List<Dish> dishes = recipeService.findAllDishes();
                    for (int i = 0; i < dishes.size(); i++) {
                        System.out.println((i + 1) + ". " + dishes.get(i).getName());
                    }
                    System.out.print("\nEnter recipe number: ");
                    int number = Integer.parseInt(scanner.nextLine());
                    if (number < 1 || number > dishes.size()) {
                        System.out.println("Invalid recipe number.");
                        continue;
                    }
                    Dish selectedDish = dishes.get(number - 1);
                    int recipeId = selectedDish.getId();
                    System.out.println("\nRecipe: "+selectedDish.getName()+"\n");
                    System.out.println("Ingredients:");
                    System.out.println(recipeService.getIngredientsByRecipeId(recipeId)+"\n");
                    System.out.println("Instructions:");
                    System.out.println(recipeService.viewInstructions(recipeId));
                    waitForEnter();
                } else if (choice == 3) {
                    System.out.println("\n=== FIND RECIPES BY INGREDIENTS ===\n");
                    System.out.println("Enter the ingredients you have, one by one.(Type 'done' when you’re finished): ");
                    List<String> userIngredients = new ArrayList<>();
                    while (true) {
                        if (scanner.hasNext()) {
                            String scingredient = scanner.nextLine().trim();
                            if (scingredient.equalsIgnoreCase("done")) {
                                System.out.println("\nSearching recipes...\n");
                                Thread.sleep(700);
                                if (userIngredients.isEmpty()) {
                                    System.out.println("No ingredients were entered. Please provide at least one ingredient to proceed.\n");
                                    continue;
                                }
                                break;
                            } else {
                                userIngredients.add(scingredient.toLowerCase());
                            }
                        }
                    }
                    userIngredients.removeIf(String::isEmpty);
                    System.out.println("Your ingredients: " + String.join(", ", userIngredients) + "\n");
                    recipeService.findMatchingDishes(userIngredients);
                    waitForEnter();
                } else if (choice == 4) {
                    System.out.println("\n=== ADD NEW RECIPE ===");
                    System.out.print("Enter recipe name:\n> ");
                    String name = scanner.nextLine();
                    System.out.print("Enter ingredients(Type 'done' when you’re finished):\n> ");
                    ArrayList<String> ingredients = new ArrayList<>();
                    while (true) {
                        if (scanner.hasNext()) {
                            String sc = scanner.nextLine().trim();
                            if (sc.equalsIgnoreCase("done")) {
                                break;
                            }
                            ingredients.add(sc.toLowerCase());
                        }
                    }
                    System.out.print("Enter instructions:\n> ");
                    String instructions = scanner.nextLine();
                    System.out.println("\nSaving recipe...\n");
                    Thread.sleep(700);
                    recipeService.addRecipe(name, ingredients, instructions);
                    System.out.println("Your recipe successfully add!");
                    waitForEnter();
                } else if (choice==5) {
                    System.out.println("\n=== RANDOM RECIPE SUGGESTION ===");
                    Dish randomDish=recipeService.getRandomRecipe();
                    System.out.println("\nToday's suggestion:\n");
                    System.out.println(randomDish.getName()+"\n");
                    System.out.println(randomDish.getInstructions());
                    System.out.println("\nEnjoy your meal!");
                    waitForEnter();
                } else if (choice == 6) {
                    System.out.print("\nThank you for using Daily Recipe App\nGoodbye!");
                    break;
                } else {
                    System.out.println("\nNumber must be between 1 and 6!\n");
                }
            } else {
                System.out.println("\nYou should enter an Integer number!\n");
                scanner.next();
            }
        }
    }
}
