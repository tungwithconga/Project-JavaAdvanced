package utils;

public class ConsoleUtils {
    public static void printHeader(String title) {
        System.out.println("\n===== " + title.toUpperCase() + " =====");
    }

    public static void printRow(String... cols) {
        for (String col : cols) {
            System.out.printf("%-15s", col);
        }
        System.out.println();
    }

    public static void printLine() {
        System.out.println("------------------------------------------------------------------");
    }
}
