package hrm.controller;

import hrm.dao.AnnouncementDao;
import hrm.service.AdminService;
import hrm.service.HolidayService;
import hrm.config.ConsoleConfig;
import hrm.config.SessionManager;

import java.util.Scanner;

public class AdminController {

    public void menu(int adminId) {

        Scanner sc = new Scanner(System.in);

        AdminService adminService = new AdminService();
        HolidayService holidayService = new HolidayService();
        AnnouncementDao announcementDAO = new AnnouncementDao();

        while (true) {

            // Session timeout check
            if (SessionManager.isSessionExpired()) {
                System.out.println("\nSession expired due to inactivity. Logging out...");
                ConsoleConfig.pressEnterToContinue(sc);
                return;
            }

            ConsoleConfig.clearScreen();
            ConsoleConfig.header("ADMIN MENU");

            System.out.println("---- EMPLOYEE MANAGEMENT ----");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");

            System.out.println("\n---- AUTHENTICATION ----");
            System.out.println("3. Reset Employee Password");

            System.out.println("\n---- LEAVE MANAGEMENT ----");
            System.out.println("4. Create Leave Balance Record");
            System.out.println("5. Update Leave Balance");

            System.out.println("\n---- COMPANY UPDATES ----");
            System.out.println("6. Add Announcement");
            System.out.println("7. Add Holiday (Company Calendar)");

            ConsoleConfig.line();
            System.out.println("0. Logout");
            ConsoleConfig.line();

            System.out.print("Choose option: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1 -> {
                    System.out.print("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Phone: ");
                    long phone = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Address: ");
                    String address = sc.nextLine();

                    System.out.print("Emergency Contact: ");
                    long emergency = sc.nextLong();
                    sc.nextLine();

                    System.out.print("DOB (YYYY-MM-DD): ");
                    String dob = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Designation: ");
                    String desig = sc.nextLine();

                    System.out.print("Joining Date (YYYY-MM-DD): ");
                    String joinDate = sc.nextLine();

                    System.out.print("Manager ID (or 0 if none): ");
                    int managerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Role (employee/manager/admin): ");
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
                    System.out.print("Enter Employee ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Password: ");
                    String newPass = sc.nextLine();

                    boolean ok = adminService.resetEmployeePassword(empId, newPass);
                    System.out.println(ok ? "Password reset successful." : "Failed to reset password.");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 4 -> {
                    System.out.print("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("CL: ");
                    int cl = sc.nextInt();
                    sc.nextLine();

                    System.out.print("SL: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    System.out.print("PL: ");
                    int pl = sc.nextInt();
                    sc.nextLine();

                    boolean ok = adminService.createLeaveBalance(empId, cl, sl, pl);
                    System.out.println(ok ? "Leave balance inserted!" : "Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 5 -> {
                    System.out.print("Emp ID: ");
                    int empId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New CL: ");
                    int cl = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New SL: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New PL: ");
                    int pl = sc.nextInt();
                    sc.nextLine();

                    boolean ok = adminService.updateLeaveBalance(empId, cl, sl, pl);
                    System.out.println(ok ? "Leave balance updated!" : "Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 6 -> {
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Message: ");
                    String msg = sc.nextLine();

                    boolean ok = announcementDAO.addAnnouncement(title, msg, adminId);
                    System.out.println(ok ? "Announcement posted!" : "Failed!");
                    SessionManager.updateActivity();
                    ConsoleConfig.pressEnterToContinue(sc);
                }

                case 7 -> {
                    System.out.print("Holiday Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Holiday Name: ");
                    String name = sc.nextLine();

                    boolean ok = holidayService.addHoliday(date, name, adminId);
                    System.out.println(ok ? "Holiday added!" : "Failed to add holiday!");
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
