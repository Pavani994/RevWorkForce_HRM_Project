package hrm.controller;

import hrm.config.ConsoleConfig;
import hrm.dao.AnnouncementDAO;
import hrm.service.AdminService;
import hrm.service.HolidayService;
import hrm.config.LogConfig;
import hrm.config.SessionManager;
import org.slf4j.Logger;

import java.util.Scanner;

public class AdminController {

    private static final Logger logger = LogConfig.getLogger(AdminController.class);

    public void menu(int adminId) {

        Scanner sc = new Scanner(System.in);

        AdminService adminService = new AdminService();
        HolidayService holidayService = new HolidayService();
        AnnouncementDAO announcementDAO = new AnnouncementDAO();

        while (true) {

            // Session timeout check
            if (SessionManager.isSessionExpired()) {
                logger.warn("\nSession expired due to inactivity. Logging out...");
                ConsoleConfig.pressEnterToContinue(sc);
                return;
            }

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("ADMIN MENU");

            logger.info("---- EMPLOYEE MANAGEMENT ----");
            logger.info("1. Add Employee");
            logger.info("2. View All Employees");

            logger.info("\n---- AUTHENTICATION ----");
            logger.info("3. Reset Employee Password");

            logger.info("\n---- LEAVE MANAGEMENT ----");
            logger.info("4. Create Leave Balance Record");
            logger.info("5. Update Leave Balance");

            logger.info("\n---- COMPANY UPDATES ----");
            logger.info("6. Add Announcement");
            logger.info("7. Add Holiday (Company Calendar)");

            ConsoleConfig.line();
            logger.info("0. Logout");
            ConsoleConfig.line();

            logger.info("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    logger.info("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Phone: ");
                    long phone = sc.nextLong();
                    sc.nextLine();

                    logger.info("Address: ");
                    String address = sc.nextLine();

                    logger.info("Emergency Contact: ");
                    long emergency = sc.nextLong();
                    sc.nextLine();

                    logger.info("DOB (YYYY-MM-DD): ");
                    String dob = sc.nextLine();

                    logger.info("Department: ");
                    String dept = sc.nextLine();

                    logger.info("Designation: ");
                    String desig = sc.nextLine();

                    logger.info("Joining Date (YYYY-MM-DD): ");
                    String joinDate = sc.nextLine();

                    logger.info("Manager ID (or 0 if none): ");
                    int managerId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Role (employee/manager/admin): ");
                    String role = sc.nextLine();

                    adminService.addEmployee(empId, phone, address, emergency, dob, dept, desig,
                            joinDate, managerId, role);

                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 2 -> {
                    adminService.viewAllEmployees();
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 3 -> {
                    logger.info("Enter Employee ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    logger.info("Enter New Password: ");
                    String newPass = sc.nextLine();

                    boolean ok = adminService.resetEmployeePassword(empId, newPass);
                    if (ok) logger.info("Password reset successful."); else logger.warn("Failed to reset password.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 4 -> {
                    logger.info("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    logger.info("CL: ");
                    int cl = sc.nextInt();
                    sc.nextLine();

                    logger.info("SL: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    logger.info("PL: ");
                    int pl = sc.nextInt();
                    sc.nextLine();

                    boolean ok = adminService.createLeaveBalance(empId, cl, sl, pl);
                    if (ok) logger.info("Leave balance inserted!"); else logger.warn("Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    logger.info("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    logger.info("New CL: ");
                    int cl = sc.nextInt();
                    sc.nextLine();

                    logger.info("New SL: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    logger.info("New PL: ");
                    int pl = sc.nextInt();
                    sc.nextLine();

                    boolean ok = adminService.updateLeaveBalance(empId, cl, sl, pl);
                    if (ok) logger.info("Leave balance updated!"); else logger.warn("Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    logger.info("Enter Title: ");
                    String title = sc.nextLine();

                    logger.info("Enter Message: ");
                    String msg = sc.nextLine();

                    boolean ok = announcementDAO.addAnnouncement(title, msg, adminId);
                    if (ok) logger.info("Announcement posted!"); else logger.warn("Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    logger.info("Holiday Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    logger.info("Holiday Name: ");
                    String name = sc.nextLine();

                    boolean ok = holidayService.addHoliday(date, name, adminId);
                    if (ok) logger.info("Holiday added!"); else logger.warn("Failed to add holiday!");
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
