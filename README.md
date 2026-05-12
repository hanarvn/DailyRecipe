# DailyRecipe

DailyRecipe is a Java CLI application built with object-oriented design and connected to a MySQL database.  
It allows users to browse recipes, view recipe instructions, search by ingredients, add new recipes, and get a random recipe.


# Features

## View All Recipes
Displays all recipes stored in the database.

Each recipe shows:
- Recipe ID
- Recipe Name

Data is loaded directly from the `recipes` table.



## View Recipe Instructions
Users can enter a recipe ID to view:
- Full cooking instructions
- Related ingredients


## Search by Ingredients
Enter the ingredients you have.  
The application returns **exact matches** and **partial matches**.


## Add a New Recipe
Users can create and store new recipes in the database.

The system:
- Inserts recipe information
- Reuses existing ingredients
- Prevents duplicate ingredients
- Connects recipes and ingredients through the `recipe_ingredients` junction table


## Random Recipe Generator
Selects and displays a random recipe from the database.

Useful for discovering new meals quickly.


# Technologies Used

- Java
- JDBC
- MySQL
- Maven
- Object-Oriented Programming (OOP)

## Database Configuration

Create a `db.properties` file inside:
src/main/resources/

Example:
```properties
db.url=jdbc:mysql://localhost:3306/recipes
db.username=your_username
db.password=your_password
```

## How to Run

1. Clone the repository:
```bash
git clone <repository-url>
```
2. Create the MySQL database

3. Configure db.properties

4. Run the application from your IDE
