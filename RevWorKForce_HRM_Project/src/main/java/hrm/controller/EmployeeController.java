package hrm.controller;

import hrm.config.ConsoleConfig;
import hrm.dao.AnnouncementDAO;
import hrm.dao.EmployeeProfileDAO;
import hrm.dao.TeamDAO;
import hrm.service.EmployeeService;
import hrm.service.GoalService;
import hrm.service.HolidayService;
import hrm.service.LeaveService;
import hrm.service.NotificationService;
import hrm.service.PerformanceService;
import hrm.config.LogConfig;
import hrm.config.SessionManager;
import org.slf4j.Logger;

import java.util.Scanner;

public class EmployeeController {

    private static final Logger logger = LogConfig.getLogger(EmployeeController.class);

    public void menu(int empId) {

        Scanner sc = new Scanner(System.in);

        EmployeeProfileDAO profileDAO = new EmployeeProfileDAO();
        AnnouncementDAO announcementDAO = new AnnouncementDAO();
        TeamDAO teamDAO = new TeamDAO();
        EmployeeService employeeService = new EmployeeService();

        LeaveService leaveService = new LeaveService();
        PerformanceService performanceService = new PerformanceService();
        NotificationService notificationService = new NotificationService();
        HolidayService holidayService = new HolidayService();
        GoalService goalService = new GoalService();

        while (true) {

            // Session timeout check
            if (SessionManager.isSessionExpired()) {
                logger.warn("\nSession expired due to inactivity. Logging out...");
                ConsoleConfig.pressEnterToContinue(sc);
                return;
            }

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("EMPLOYEE MENU");

            logger.info("---- PROFILE ----");
            logger.info("1. View Profile");
            logger.info("2. Update Profile");
            logger.info("3. Change Password");

            logger.info("\n---- LEAVE MANAGEMENT ----");
            logger.info("4. View Leave Balance");
            logger.info("5. Apply Leave");
            logger.info("6. View My Leave Requests");
            logger.info("7. Cancel Pending Leave");

            logger.info("\n---- PERFORMANCE MANAGEMENT ----");
            logger.info("8. Submit Self Review");
            logger.info("9. View Performance Feedback");

            logger.info("\n---- GOALS ----");
            logger.info("10. Set Goal");
            logger.info("11. View My Goals");
            logger.info("12. Update Goal Progress");

            logger.info("\n---- REPORTING ----");
            logger.info("13. View My Manager");

            logger.info("\n---- NOTIFICATIONS ----");
            logger.info("14. View Notifications");
            logger.info("15. View Announcements");
            logger.info("16. View Holiday Calendar");

            ConsoleConfig.line();
            logger.info("0. Logout");
            ConsoleConfig.line();

            logger.info("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    profileDAO.viewProfile(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 2 -> {
                    logger.info("New Phone: ");
                    long phone = sc.nextLong();
                    sc.nextLine();

                    logger.info("New Address: ");
                    String address = sc.nextLine();

                    logger.info("Emergency Contact: ");
                    long emergency = sc.nextLong();
                    sc.nextLine();

                    boolean updated = profileDAO.updateProfile(empId, phone, address, emergency);
                    if (updated) logger.info("Profile updated."); else logger.warn("Update failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 3 -> {
                    logger.info("Old Password: ");
                    String oldPass = sc.nextLine();

                    logger.info("New Password: ");
                    String newPass = sc.nextLine();

                    boolean ok = employeeService.changePassword(empId, oldPass, newPass);
                    if (ok) logger.info("Password changed successfully."); else logger.warn("Password change failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 4 -> {
                    leaveService.viewLeaveBalance(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    logger.info("From Date (YYYY-MM-DD): ");
                    String fromDate = sc.nextLine();

                    logger.info("To Date (YYYY-MM-DD): ");
                    String toDate = sc.nextLine();

                    logger.info("Leave Type (cl/sl/pl): ");
                    String leaveType = sc.nextLine();

                    logger.info("Reason: ");
                    String reason = sc.nextLine();

                    boolean applied = leaveService.applyLeaveService(empId, fromDate, toDate, leaveType, reason);
                    if (applied) logger.info("Leave applied."); else logger.warn("Leave application failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    leaveService.viewMyLeaves(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    logger.info("Enter Leave ID: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    boolean ok = leaveService.cancelPendingLeave(empId, leaveId);
                    if (ok) logger.info("Leave cancelled."); else logger.warn("Cannot cancel leave.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 8 -> {
                    logger.info("Deliverables: ");
                    String deliverables = sc.nextLine();

                    logger.info("Accomplishments: ");
                    String accomplishments = sc.nextLine();

                    logger.info("Improvements: ");
                    String improvements = sc.nextLine();

                    logger.info("Self Rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    logger.info("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    boolean ok = performanceService.submitSelfReview(empId, deliverables, accomplishments, improvements, rating, year);
                    if (ok) logger.info("Self review submitted."); else logger.warn("Submission failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 9 -> {
                    logger.info("Enter Review ID: ");
                    int reviewId = sc.nextInt();
                    sc.nextLine();

                    performanceService.viewManagerFeedbackByReviewId(reviewId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 10 -> {
                    logger.info("Goal Description: ");
                    String desc = sc.nextLine();

                    logger.info("Deadline: ");
                    String deadline = sc.nextLine();

                    logger.info("Weightage: ");
                    String weightage = sc.nextLine();

                    logger.info("Success Metrics: ");
                    String metrics = sc.nextLine();

                    boolean ok = goalService.addGoal(empId, desc, deadline, weightage, metrics);
                    if (ok) logger.info("Goal added."); else logger.warn("Failed to add goal.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 11 -> {
                    goalService.viewMyGoals(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 12 -> {
                    logger.info("Goal ID: ");
                    int goalId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Progress %: ");
                    int progress = sc.nextInt();
                    sc.nextLine();

                    logger.info("Status: ");
                    String status = sc.nextLine();

                    boolean ok = goalService.updateGoalProgress(empId, goalId, progress, status);
                    if (ok) logger.info("Progress updated."); else logger.warn("Failed to update.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 13 -> {
                    teamDAO.viewMyManager(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 14 -> {
                    notificationService.viewUnreadNotifications(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 15 -> {
                    announcementDAO.viewAnnouncements();
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 16 -> {
                    holidayService.viewHolidays();
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 0 -> {
                    logger.info("Logged out.");
                    ConsoleConfig.pressEnterToContinue(sc);
                    return;
                }

                default -> {
                    logger.warn("Invalid choice.");
                    ConsoleConfig.pressEnterToContinue(sc);
                }
            }
        }
    }
}
