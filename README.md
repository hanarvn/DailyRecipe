# DailyRecipe

DailyRecipe is a Java CLI application built with object-oriented design and connected to a MySQL database.  
It allows users to browse recipes, view recipe instructions, search by ingredients, add new recipes, and get a random recipe.

<img width="1126" height="585" alt="Screenshot 2026-04-27 031255" src="https://github.com/user-attachments/assets/313848b7-4bbb-4d56-a1f7-5a96d5881166" />



## Features

## View All Recipes
Displays all recipes stored in the database.

Each recipe shows:
- Recipe ID
- Recipe Name

Data is loaded directly from the `recipes` table.

<img width="1126" height="464" alt="Screenshot 2026-04-28 044146" src="https://github.com/user-attachments/assets/74339b16-89cf-4211-95b3-f77005533dad" />



## View Recipe Instructions
Users can enter a recipe ID to view:
- Full cooking instructions
- Related ingredients

<img width="1126" height="812" alt="Screenshot 2026-04-28 051858" src="https://github.com/user-attachments/assets/2736f447-56f4-418f-963a-06c955415c3c" />



## Search by Ingredients
Enter the ingredients you have.  
The application returns **exact matches** and **partial matches**.

<img width="1126" height="692" alt="Screenshot 2026-04-28 051040" src="https://github.com/user-attachments/assets/fb6059cd-1ea9-4300-a71a-7a70ed59365a" />



## Add a New Recipe
Users can create and store new recipes in the database.

The system:
- Inserts recipe information
- Reuses existing ingredients
- Prevents duplicate ingredients
- Connects recipes and ingredients through the `recipe_ingredients` junction table

<img width="1126" height="526" alt="Screenshot 2026-04-28 045030" src="https://github.com/user-attachments/assets/e65f9761-306b-448b-88dd-8868649cd354" />



## Random Recipe Generator
Selects and displays a random recipe from the database.

Useful for discovering new meals quickly.

<img width="1126" height="447" alt="Screenshot 2026-04-28 044448" src="https://github.com/user-attachments/assets/67aeb23d-0fdf-42e8-8fd3-907973c36e51" />



## Technologies Used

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
