package hrm.controller;

import hrm.dao.ManagerDao;
import hrm.dao.PerformanceDao;
import hrm.config.ConsoleConfig;
import java.util.Scanner;

public class ManagerController {

    public void menu(int managerId) {
        Scanner sc = new Scanner(System.in);

        ManagerDao managerDAO = new ManagerDao();
        PerformanceDao performanceDAO = new PerformanceDao();

        while (true) {

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("MANAGER MENU");

            System.out.println("---- TEAM MANAGEMENT ----");
            System.out.println("1. View Direct Reportees");
            System.out.println("2. View Team Attendance Summary");


            System.out.println("\n---- LEAVE MANAGEMENT ----");
            System.out.println("3. View Team Leave Requests");
            System.out.println("4. Approve Leave Request");
            System.out.println("5. Reject Leave Request");

            System.out.println("\n---- PERFORMANCE MANAGEMENT ----");
            System.out.println("6. View Team Performance Reviews");
            System.out.println("7. Give Performance Feedback");

            System.out.println("\n---- GOALS ----");
            System.out.println("8. View Team Goals");
            System.out.println("9. Provide Goal Guidance");

            ConsoleConfig.line();
            System.out.println("0. Logout");
            ConsoleConfig.line();

            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    managerDAO.viewDirectReportees(managerId);
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 2 -> {
                    managerDAO.viewTeamAttendanceSummary(managerId);
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 3 -> {
                    managerDAO.viewTeamLeaveRequests(managerId);
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 4 -> {
                    System.out.print("Leave ID to approve: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Comment: ");
                    String comment = sc.nextLine();

                    boolean ok = managerDAO.updateLeaveStatus(leaveId, "approved", comment);
                    System.out.println(ok ? "Leave approved!" : "Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    System.out.print("Leave ID to reject: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Comment: ");
                    String comment = sc.nextLine();

                    boolean ok = managerDAO.updateLeaveStatus(leaveId, "rejected", comment);
                    System.out.println(ok ? "Leave rejected!" : "Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    performanceDAO.viewTeamPerformanceReviews(managerId);
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    System.out.print("Review ID: ");
                    int reviewId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Feedback: ");
                    String feedback = sc.nextLine();

                    boolean ok = performanceDAO.managerFeedback(reviewId, rating, feedback);
                    System.out.println(ok ? "Feedback submitted!" : "Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 0 -> {
                    System.out.println("Logged out!");
                    ConsoleConfig.pressEnterToContinue(sc);
                    return;
                }


                default -> {
                    System.out.println("Invalid choice!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }
            }
        }
    }
}
