import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome! Let’s find out what you can cook today.\nEnter the ingredients you have, one by one.\nType 'done' when you’re finished.");
        Scanner scanner = new Scanner(System.in);
        List<String> userIngredients = new ArrayList<>();
        boolean flag = false;
        while (!flag) {
            userIngredients.clear();
            while (true) {
                    String scingredient = scanner.next();
                    if (scingredient.equalsIgnoreCase("done")) {
                        if (userIngredients.isEmpty()) {
                            System.out.println("No ingredients were entered. Please provide at least one ingredient to proceed.\n");
                            continue;
                        }
                        break;
                    } else {
                        userIngredients.add(scingredient.toLowerCase());
                    }

            }
            System.out.println("Your ingredients: " + String.join(", ", userIngredients) + "\n");
            DataHandler.findMatchingDishes(userIngredients);
            System.out.println("\nWould you like to search again? (yes/no)");
            String scChoice = scanner.next();
            if (!scChoice.equalsIgnoreCase("yes")) {
                flag = true;
                System.out.println("Thank you for using the daily recipe. Goodbye!");
                scanner.close();
            } else {
                System.out.println("\nEnter the ingredients you have, one by one.\nType 'done' when you’re finished.");
            }
        }


    }
}