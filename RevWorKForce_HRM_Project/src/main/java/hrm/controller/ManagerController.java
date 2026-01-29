package hrm.controller;

import hrm.dao.ManagerDAO;
import hrm.dao.PerformanceDAO;
import hrm.config.ConsoleConfig;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.util.Scanner;

public class ManagerController {

    private static final Logger logger = LogConfig.getLogger(ManagerController.class);

    public void menu(int managerId) {
        Scanner sc = new Scanner(System.in);

        ManagerDAO managerDAO = new ManagerDAO();
        PerformanceDAO performanceDAO = new PerformanceDAO();

        while (true) {

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("MANAGER MENU");

            logger.info("---- TEAM MANAGEMENT ----");
            logger.info("1. View Direct Reportees");
            logger.info("2. View Team Attendance Summary");

            logger.info("\n---- LEAVE MANAGEMENT ----");
            logger.info("3. View Team Leave Requests");
            logger.info("4. Approve Leave Request");
            logger.info("5. Reject Leave Request");

            logger.info("\n---- PERFORMANCE MANAGEMENT ----");
            logger.info("6. View Team Performance Reviews");
            logger.info("7. Give Performance Feedback");

            logger.info("\n---- GOALS ----");
            logger.info("8. View Team Goals");
            logger.info("9. Provide Goal Guidance");

            ConsoleConfig.line();
            logger.info("0. Logout");
            ConsoleConfig.line();

            logger.info("Choose option: ");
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
                    logger.info("Leave ID to approve: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Comment: ");
                    String comment = sc.nextLine();

                    boolean ok = managerDAO.updateLeaveStatus(leaveId, "approved", comment);
                    if (ok) logger.info("Leave approved!"); else logger.warn("Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    logger.info("Leave ID to reject: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Comment: ");
                    String comment = sc.nextLine();

                    boolean ok = managerDAO.updateLeaveStatus(leaveId, "rejected", comment);
                    if (ok) logger.info("Leave rejected!"); else logger.warn("Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    performanceDAO.viewTeamPerformanceReviews(managerId);
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    logger.info("Review ID: ");
                    int reviewId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    logger.info("Feedback: ");
                    String feedback = sc.nextLine();

                    boolean ok = performanceDAO.managerFeedback(reviewId, rating, feedback);
                    if (ok) logger.info("Feedback submitted!"); else logger.warn("Failed!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 0 -> {
                    logger.info("Logged out!");
                    ConsoleConfig.pressEnterToContinue(sc);
                    return;
                }

                default -> {
                    logger.warn("Invalid choice!");
                    ConsoleConfig.pressEnterToContinue(sc);
                }
            }
        }
    }
}
