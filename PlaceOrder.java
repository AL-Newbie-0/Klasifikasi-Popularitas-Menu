import java.util.LinkedHashMap;
import java.util.Map;

public class PlaceOrder {
    private final Map<String, Double> menu;

    public PlaceOrder() {
        menu = new LinkedHashMap<>();
        menu.put("Espresso", 2.50);
        menu.put("Americano", 3.00);
        menu.put("Latte", 4.25);
        menu.put("Matcha Latte", 4.75);
        menu.put("Iced Tea", 2.75);
    }

    public void displayMenu() {
        System.out.println("\n=== Drink Menu ===");
        int index = 1;
        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            System.out.printf("%d. %-14s $%.2f%n", index++, entry.getKey(), entry.getValue());
        }
    }

    public int getMenuSize() {
        return menu.size();
    }

    public String createOrder(int choice, int quantity) {
        if (choice < 1 || choice > menu.size()) {
            return "Invalid drink selection.";
        }
        if (quantity <= 0) {
            return "Quantity must be at least 1.";
        }

        String selectedDrink = null;
        double unitPrice = 0.0;
        int current = 1;

        for (Map.Entry<String, Double> entry : menu.entrySet()) {
            if (current == choice) {
                selectedDrink = entry.getKey();
                unitPrice = entry.getValue();
                break;
            }
            current++;
        }

        double total = unitPrice * quantity;
        return String.format(
            "%n--- Order Confirmation ---%n" +
            "Drink    : %s%n" +
            "Quantity : %d%n" +
            "Unit Price: $%.2f%n" +
            "Total    : $%.2f%n" +
            "--------------------------",
            selectedDrink, quantity, unitPrice, total
        );
    }
}