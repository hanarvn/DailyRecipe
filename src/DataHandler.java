import java.util.*;

public class DataHandler {

    public static List<Ingredient> allIngredient = new ArrayList<>(Arrays.asList(
            new Ingredient("Chicken", Category.PROTEIN),
            new Ingredient("Egg",Category.PROTEIN),
            new Ingredient("Beef", Category.PROTEIN),
            new Ingredient("Fish", Category.PROTEIN),
            new Ingredient("Rice", Category.GRAINS),
            new Ingredient("Pasta",Category.GRAINS),
            new Ingredient("Bread",Category.GRAINS),
            new Ingredient("Milk", Category.DAIRY),
            new Ingredient("Butter",Category.DAIRY),
            new Ingredient("Cheese",Category.DAIRY),
            new Ingredient("Cream",Category.DAIRY),
            new Ingredient("Tomato", Category.VEGETABLES),
            new Ingredient("Onion",Category.VEGETABLES),
            new Ingredient("Garlic",Category.VEGETABLES),
            new Ingredient("Lemon",Category.VEGETABLES),
            new Ingredient("Carrot",Category.VEGETABLES),
            new Ingredient("Potato",Category.VEGETABLES),
            new Ingredient("Mushroom",Category.VEGETABLES),
            new Ingredient("Spinach",Category.VEGETABLES)


    ));

    public static List<Dish> allDish = new ArrayList<>();

    static {
        allDish.add(
                new Dish("Spaghetti Bolognese",
                        Arrays.asList(
                                findIngredient("pasta"),
                                findIngredient("tomato"),
                                findIngredient("beef"),
                                findIngredient("onion"),
                                findIngredient("garlic")))
        );
        allDish.add(
                new Dish(" Grilled Salmon",
                        Arrays.asList(
                                findIngredient("fish"),
                                findIngredient("lemon"),
                                findIngredient("butter")))
        );
        allDish.add(
                new Dish("Beef Burger",
                        Arrays.asList(
                                findIngredient("beef"),
                                findIngredient("bread"),
                                findIngredient("cheese"),
                                findIngredient("tomato"),
                                findIngredient("onion")))
        );
        allDish.add(
                new Dish("Chicken Alfredo Pasta",
                        Arrays.asList(
                                findIngredient("pasta"),
                                findIngredient("butter"),
                                findIngredient("cheese"),
                                findIngredient("garlic"),
                                findIngredient("chicken"),
                                findIngredient("cream")))
        );
        allDish.add(
                new Dish("Vegetable Soup",
                        Arrays.asList(
                                findIngredient("carrot"),
                                findIngredient("onion"),
                                findIngredient("potato")))
        );
        allDish.add(
                new Dish("Scrambled Eggs",
                        Arrays.asList(
                                findIngredient("butter"),
                                findIngredient("egg")))
        );
        allDish.add(
                new Dish("Cheese Omelette",
                        Arrays.asList(
                                findIngredient("egg"),
                                findIngredient("cheese"),
                                findIngredient("butter")))
        );
        allDish.add(
                new Dish("Chicken Curry",
                        Arrays.asList(
                                findIngredient("chicken"),
                                findIngredient("cream"),
                                findIngredient("onion"),
                                findIngredient("garlic"),
                                findIngredient("tomato")))

        );
        allDish.add(
                new Dish("Garlic Bread",
                        Arrays.asList(
                                findIngredient("garlic"),
                                findIngredient("bread"),
                                findIngredient("butter")))

        );
        allDish.add(
                new Dish("Vegetable Stir Fry",
                        Arrays.asList(
                                findIngredient("potato"),
                                findIngredient("carrot"),
                                findIngredient("onion"),
                                findIngredient("garlic")))
        );
        allDish.add(
                new Dish("Mushroom Risotto",
                        Arrays.asList(
                                findIngredient("mushroom"),
                                findIngredient("cream"),
                                findIngredient("butter"),
                                findIngredient("rice"),
                                findIngredient("onion")))
        );
        allDish.add(
                new Dish("Spinach Omelette",
                        Arrays.asList(
                                findIngredient("spinach"),
                                findIngredient("egg"),
                                findIngredient("cheese"),
                                findIngredient("butter")))
        );
        allDish.add(
                new Dish("Mushroom Soup",
                        Arrays.asList(
                                findIngredient("mushroom"),
                                findIngredient("onion"),
                                findIngredient("garlic"),
                                findIngredient("cream"),
                                findIngredient("butter")))
        );

    }

    public static Ingredient findIngredient(String name) {
        for (int i = 0; i < allIngredient.size(); i++) {
            if (allIngredient.get(i).getName().equalsIgnoreCase(name)) {
                return allIngredient.get(i);
            }
        }
        return null;
    }
    public static void findMatchingDishes(List<String> userIngredients){
        String exactMatches="";
        String partialMatches="";
        for (int i = 0; i < allDish.size(); i++) {
            Dish dish=allDish.get(i);
            List<Ingredient> dishIngredient=dish.getIngredients();
            int count=0;
            for (int j = 0; j < dishIngredient.size(); j++) {
               String ingredientName= dishIngredient.get(j).getName().toLowerCase();
               if (userIngredients.contains(ingredientName)){
                   count++;
               }
            }
            if (count==dishIngredient.size()){
                exactMatches +=dish.getName()+"\n";
            } else if (count>=(dishIngredient.size()*0.7)) {
                partialMatches +=dish.getName()+"\n";
            }
        }
        if (!exactMatches.isEmpty()) {
            System.out.print("You can cook:\n" + exactMatches);
        } else {
            System.out.print("No exact matches found.\n");
        }
        if (!partialMatches.isEmpty()) {
            System.out.print("\nYou might be able to cook (missing some ingredients):\n" + partialMatches);
        }
    }
}
