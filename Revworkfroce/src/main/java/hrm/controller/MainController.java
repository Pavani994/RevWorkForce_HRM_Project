package hrm.controller;

import hrm.dao.EmployeeDao;
import hrm.service.NotificationService;
import hrm.config.ConsoleConfig;
import hrm.config.SessionManager;

import java.util.Scanner;

public class MainController {

    private Scanner sc = new Scanner(System.in);
    private EmployeeDao employeeDAO = new EmployeeDao();
    private NotificationService notificationService = new NotificationService();

    public void start() {

        while (true) {

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("REWORKFORCE HRM - LOGIN");

            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String role = employeeDAO.login(empId, password);

            if (role != null) {

                int unread = notificationService.getUnreadCount(empId);

                System.out.println("\nLogin Successful!");
                System.out.println("Role: " + role.toUpperCase());
                System.out.println("Unread Notifications: " + unread);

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
                System.out.println("Invalid credentials!");
                ConsoleConfig.pressEnterToContinue(sc);
            }
        }
    }
}
