package hrm.controller;

import hrm.dao.AnnouncementDao;
import hrm.dao.EmployeeProfileDao;
import hrm.dao.TeamDao;
import hrm.service.EmployeeService;
import hrm.service.GoalService;
import hrm.service.HolidayService;
import hrm.service.LeaveService;
import hrm.service.NotificationService;
import hrm.service.PerformanceService;
import hrm.config.ConsoleConfig;
import hrm.config.SessionManager;

import java.util.Scanner;

public class EmployeeController {

    public void menu(int empId) {

        Scanner sc = new Scanner(System.in);

        EmployeeProfileDao profileDAO = new EmployeeProfileDao();
        AnnouncementDao announcementDAO = new AnnouncementDao();
        TeamDao teamDAO = new TeamDao();
        EmployeeService employeeService = new EmployeeService();

        LeaveService leaveService = new LeaveService();
        PerformanceService performanceService = new PerformanceService();
        NotificationService notificationService = new NotificationService();
        HolidayService holidayService = new HolidayService();
        GoalService goalService = new GoalService();

        while (true) {

            // Session timeout check
            if (SessionManager.isSessionExpired()) {
                System.out.println("\nSession expired due to inactivity. Logging out...");
                ConsoleConfig.pressEnterToContinue(sc);
                return;
            }

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("EMPLOYEE MENU");

            System.out.println("---- PROFILE ----");
            System.out.println("1. View Profile");
            System.out.println("2. Update Profile");
            System.out.println("3. Change Password");

            System.out.println("\n---- LEAVE MANAGEMENT ----");
            System.out.println("4. View Leave Balance");
            System.out.println("5. Apply Leave");
            System.out.println("6. View My Leave Requests");
            System.out.println("7. Cancel Pending Leave");

            System.out.println("\n---- PERFORMANCE MANAGEMENT ----");
            System.out.println("8. Submit Self Review");
            System.out.println("9. View Performance Feedback");

            System.out.println("\n---- GOALS ----");
            System.out.println("10. Set Goal");
            System.out.println("11. View My Goals");
            System.out.println("12. Update Goal Progress");

            System.out.println("\n---- REPORTING ----");
            System.out.println("13. View My Manager");

            System.out.println("\n---- NOTIFICATIONS ----");
            System.out.println("14. View Notifications");
            System.out.println("15. View Announcements");
            System.out.println("16. View Holiday Calendar");

            ConsoleConfig.line();
            System.out.println("0. Logout");
            ConsoleConfig.line();

            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    profileDAO.viewProfile(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 2 -> {
                    System.out.print("New Phone: ");
                    long phone = sc.nextLong();
                    sc.nextLine();

                    System.out.print("New Address: ");
                    String address = sc.nextLine();

                    System.out.print("Emergency Contact: ");
                    long emergency = sc.nextLong();
                    sc.nextLine();

                    boolean updated = profileDAO.updateProfile(empId, phone, address, emergency);
                    System.out.println(updated ? "Profile updated." : "Update failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 3 -> {
                    System.out.print("Old Password: ");
                    String oldPass = sc.nextLine();

                    System.out.print("New Password: ");
                    String newPass = sc.nextLine();

                    boolean ok = employeeService.changePassword(empId, oldPass, newPass);
                    System.out.println(ok ? "Password changed successfully." : "Password change failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 4 -> {
                    leaveService.viewLeaveBalance(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    System.out.print("From Date (YYYY-MM-DD): ");
                    String fromDate = sc.nextLine();

                    System.out.print("To Date (YYYY-MM-DD): ");
                    String toDate = sc.nextLine();

                    System.out.print("Leave Type (cl/sl/pl): ");
                    String leaveType = sc.nextLine();

                    System.out.print("Reason: ");
                    String reason = sc.nextLine();

                    boolean applied = leaveService.applyLeaveService(empId, fromDate, toDate, leaveType, reason);
                    System.out.println(applied ? "Leave applied." : "Leave application failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    leaveService.viewMyLeaves(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    System.out.print("Enter Leave ID: ");
                    int leaveId = sc.nextInt();
                    sc.nextLine();

                    boolean ok = leaveService.cancelPendingLeave(empId, leaveId);
                    System.out.println(ok ? "Leave cancelled." : "Cannot cancel leave.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 8 -> {
                    System.out.print("Deliverables: ");
                    String deliverables = sc.nextLine();

                    System.out.print("Accomplishments: ");
                    String accomplishments = sc.nextLine();

                    System.out.print("Improvements: ");
                    String improvements = sc.nextLine();

                    System.out.print("Self Rating (1-5): ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    boolean ok = performanceService.submitSelfReview(empId, deliverables, accomplishments, improvements, rating, year);
                    System.out.println(ok ? "Self review submitted." : "Submission failed.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 9 -> {
                    System.out.print("Enter Review ID: ");
                    int reviewId = sc.nextInt();
                    sc.nextLine();

                    performanceService.viewManagerFeedbackByReviewId(reviewId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 10 -> {
                    System.out.print("Goal Description: ");
                    String desc = sc.nextLine();

                    System.out.print("Deadline: ");
                    String deadline = sc.nextLine();

                    System.out.print("Weightage: ");
                    String weightage = sc.nextLine();

                    System.out.print("Success Metrics: ");
                    String metrics = sc.nextLine();

                    boolean ok = goalService.addGoal(empId, desc, deadline, weightage, metrics);
                    System.out.println(ok ? "Goal added." : "Failed to add goal.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 11 -> {
                    goalService.viewMyGoals(empId);
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 12 -> {
                    System.out.print("Goal ID: ");
                    int goalId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Progress %: ");
                    int progress = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Status: ");
                    String status = sc.nextLine();

                    boolean ok = goalService.updateGoalProgress(empId, goalId, progress, status);
                    System.out.println(ok ? "Progress updated." : "Failed to update.");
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
                    System.out.println("Logged out.");
                    ConsoleConfig.pressEnterToContinue(sc);
                    return;
                }

                default -> {
                    System.out.println("Invalid choice.");
                    ConsoleConfig.pressEnterToContinue(sc);
                }
            }
        }
    }
}
