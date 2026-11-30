import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DatasetManager {
    private final List<String> dataset = new ArrayList<>();

    public void runMenu(Scanner scanner) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Menu ---");
            System.out.println("1 to insert data set");
            System.out.println("2 clean dataset");
            System.out.println("3 go back to Main");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    List<String> dummyData = Arrays.asList(
                        "ID: 101 | Name: Alice | Score: 88",
                        "ID: 102 | Name: Bob   | Score: 92",
                        "ID: 103 | Name: Clara | Score: 79",
                        "ID: 104 | Name: David | Score: 95"
                    );

                    dataset.addAll(dummyData);

                    System.out.println("\nReading dataset:");
                    for (String record : dataset) {
                        System.out.println(record);
                    }
                    System.out.println("Data have been added.");
                    break;

                case "2":
                    dataset.clear();
                    System.out.println("\nAll dataset has been cleaned. Current size: " + dataset.size());
                    break;

                case "3":
                    running = false;
                    System.out.println("\nGoing back to Main...");
                    break;

                default:
                    System.out.println("Invalid option. Please enter 1, 2, or 3.");
            }
        }
    }

    public List<String> getDataset() {
        return dataset;
    }
}