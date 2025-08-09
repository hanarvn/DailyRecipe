# DailyRecipe

**DailyRecipe** is a simple Java console application that helps you discover what dishes you can cook based on the ingredients you have.

---

## Features

- Input your available ingredients one by one  
- Shows dishes you can cook exactly with the ingredients you have  
- Suggests dishes you can almost cook (at least 70% ingredient match)  
- Allows repeated searches with new ingredient lists  

---

## Project Structure

- `Main.java` — Main class handling user interaction  
- `DataHandler.java` — Manages ingredient and dish data and matching logic  
- `Dish.java` — Dish model containing name and list of ingredients  
- `Ingredient.java` — Ingredient model containing name and category  
- `Category.java` — Enum for ingredient categories (PROTEIN, VEGETABLES, GRAINS, DAIRY)  

---

## How to Run

1. Ensure Java is installed on your computer.  
2. Compile and run `Main.java` using an IDE like IntelliJ IDEA or via the command line.  
3. Follow the on-screen prompts to enter ingredients and get recipe suggestions.

---

## How to Extend

- Add more ingredients and dishes in the `DataHandler` class.  
- Adjust the match percentage in the matching logic to control strictness.  
- Add features like recipe instructions or ingredient substitutes.

---
