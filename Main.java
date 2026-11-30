import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlaceOrder placeOrderSystem = new PlaceOrder();
        DatasetManager datasetmanagerSystem = new DatasetManager();

        boolean running = true;
        while (running) {
            displayNavbar();
            System.out.print("Select system (0 to exit): ");
            int navChoice = readInt(scanner);

            switch (navChoice) {
                case 1:
                    runDrinkOrderSystem(scanner, placeOrderSystem);
                    break;
                case 2:
                    datasetmanagerSystem.runMenu(scanner);
                    break;
                case 3:
                    DrinkPopularity.showMenu(scanner);
                    break;
                case 4:
                    DrinkRankingExporter.exportRanking("drink_ranking_2026.txt");
                break;
                case 0:
                    System.out.println("Exiting application. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Choose from the navigation bar.");
                    break;
            }
        }

        scanner.close();
    }

    private static void displayNavbar() {
        System.out.println("\n==========================================");
        System.out.println("  NAVBAR : [1] Drink Order | [2] Dataset | [3] Ranking | [4] Export | [0] Exit");
        System.out.println("==========================================");
    }

    private static void runDrinkOrderSystem(Scanner scanner, PlaceOrder orderSystem) {
        System.out.println("\n--- Entered: Drink Ordering System ---");
        while (true) {
            orderSystem.displayMenu();
            System.out.print("Enter drink number (or 0 to return to navbar): ");

            int choice = readInt(scanner);
            if (choice == 0) {
                System.out.println("Returning to main navbar...");
                break;
            }

            if (choice < 1 || choice > orderSystem.getMenuSize()) {
                System.out.println("Please choose a valid option from the menu.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = readInt(scanner);

            String receipt = orderSystem.createOrder(choice, quantity);
            System.out.println(receipt);
        }
    }


    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.print("Please enter a valid number: ");
                scanner.nextLine();
            }
        }
    }
}