package hrm.controller;

import hrm.config.ConsoleConfig;
import hrm.dao.EmployeeDAO;
import hrm.service.NotificationService;
import hrm.config.LogConfig;
import hrm.config.SessionManager;
import org.slf4j.Logger;

import java.util.Scanner;

public class MainController {

    private static final Logger logger = LogConfig.getLogger(MainController.class);
    private Scanner sc = new Scanner(System.in);
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    private NotificationService notificationService = new NotificationService();

    public void start() {

        while (true) {

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("REWORKFORCE HRM - LOGIN");

            logger.info("Enter Employee ID: ");
            int empId = sc.nextInt();
            sc.nextLine();

            logger.info("Enter Password: ");
            String password = sc.nextLine();

            String role = employeeDAO.login(empId, password);

            if (role != null) {

                int unread = notificationService.getUnreadCount(empId);

                logger.info("\nLogin Successful!");
                logger.info("Role: {}", role.toUpperCase());
                logger.info("Unread Notifications: {}", unread);

                ConsoleConfig.pressEnterToContinue(sc);

                // Start session tracking
                SessionManager.startSession();

                // Redirect based on role
                if (role.equalsIgnoreCase("admin")) {
                    new AdminController().menu(empId);
                } else if (role.equalsIgnoreCase("manager")) {
                    new ManagerController().menu(empId);
                } else {
                    new EmployeeController().menu(empId);
                }

            } else {
                logger.warn("Invalid credentials!");
                ConsoleConfig.pressEnterToContinue(sc);
            }
        }
    }
}
