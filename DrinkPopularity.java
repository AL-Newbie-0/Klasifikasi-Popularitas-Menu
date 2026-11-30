import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class DrinkPopularity {

    static class Drink {
        String name;
        int orders;

        Drink(String name, int orders) {
            this.name = name;
            this.orders = orders;
        }
    }

    public static void showMenu(Scanner scanner) {
        List<Drink> drinks = new ArrayList<>();
        drinks.add(new Drink("Coffee", 42));
        drinks.add(new Drink("Tea", 35));
        drinks.add(new Drink("Matcha Latte", 20));
        drinks.add(new Drink("Iced Chocolate", 15));
        drinks.add(new Drink("Orange Juice", 12));

        drinks.sort(Comparator.comparingInt((Drink d) -> d.orders).reversed());

        boolean inDrinkMenu = true;

        while (inDrinkMenu) {
            System.out.println("\n==== most popular ===");
            for (int i = 0; i < drinks.size(); i++) {
                System.out.println((i + 1) + ". " + drinks.get(i).name);
            }

            System.out.println("\n1. Show Drink Order Data");
            System.out.println("2. Back to Main");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                showDrinkDetails(scanner, drinks);
            } else if (choice.equals("2")) {
                inDrinkMenu = false; // Returns control to your main file
            } else {
                System.out.println("Invalid input. Please enter 1 or 2.");
            }
        }
    }

    private static void showDrinkDetails(Scanner scanner, List<Drink> drinks) {
        while (true) {
            System.out.println("\n--- DRINK ORDER DATA ---");
            for (Drink drink : drinks) {
                System.out.println(drink.name + " = " + drink.orders + " orders");
            }
            System.out.println("------------------------");
            System.out.println("2. Back to Popularity Ranking");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("2")) {
                break;
            } else {
                System.out.println("Invalid input. Please enter 2 to go back.");
            }
        }
    }
}