package hrm.config;

import org.slf4j.Logger;

import java.util.Scanner;

public class ConsoleConfig {

    private static final Logger logger = LogConfig.getLogger(ConsoleConfig.class);

    public static void line() {
        logger.info("--------------------------------------------------");
    }

    public static void header(String title) {
        logger.info("\n==================================================");
        logger.info("   {}", title);
        logger.info("==================================================");
    }

    // Pause until user presses ENTER
    public static void pressEnterToContinue(Scanner sc) {
        logger.info("");
        line();
        logger.info("Press ENTER to continue...");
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
