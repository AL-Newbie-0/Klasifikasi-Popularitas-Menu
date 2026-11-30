import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;

public class DrinkRankingExporter {

    public static void exportRanking(String filePath) {
        List<String> drinks = Arrays.asList(
            "coffee",
            "tea",
            "matcha",
            "hot chocolate",
            "iced latte"
        );

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("=== rangking 2026 ===");
            for (int i = 0; i < drinks.size(); i++) {
                writer.println((i + 1) + ". " + drinks.get(i));
            }
            System.out.println("Successfully exported drink ranking to " + filePath);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    // Standalone test
    public static void main(String[] args) {
        exportRanking("drink_ranking_2026.txt");
    }
}