package hrm.config;

import java.util.Scanner;

public class ConsoleConfig {

    public static void line() {
        System.out.println("--------------------------------------------------");
    }

    public static void header(String title) {
        System.out.println("\n==================================================");
        System.out.println("   " + title);
        System.out.println("==================================================");
    }

    // Pause until user presses ENTER
    public static void pressEnterToContinue(Scanner sc) {
        System.out.println();
        line();
        System.out.print("Press ENTER to continue...");
        sc.nextLine();
    }

    // Clear console (works in terminals; in IntelliJ sometimes it won't clear fully)
    public static void clearScreen() {
        try {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        } catch (Exception ignored) {
        }
    }
}
