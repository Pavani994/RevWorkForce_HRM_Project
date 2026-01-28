package hrm.service;

import hrm.dao.AdminDao;
import hrm.config.PasswordConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdminService {

    private static final Logger logger = LoggerFactory.getLogger(AdminService.class);
    private final AdminDao adminDAO;

    // Constructor for testing
    public AdminService(AdminDao adminDAO) {
        this.adminDAO = adminDAO;
    }

    // Default constructor for real app
    public AdminService() {
        this.adminDAO = new AdminDao();
    }

    // ================= ADD EMPLOYEE =================
    public boolean addEmployee(int empId, long phone, String address, long emergency,
                               String dob, String dept, String desig,
                               String joinDate, int managerId, String role) {

        logger.info("Adding employee {}", empId);

        boolean empCreated = adminDAO.addEmployee(empId, phone, address, emergency, dob,
                dept, desig, joinDate, managerId, role);

        if (!empCreated) {
            logger.error("Employee creation failed for {}", empId);
            return false;
        }

        String tempPassword = "Welcome@123";
        String hashedPassword = PasswordConfig.hashPassword(tempPassword);

        boolean loginCreated = adminDAO.createLogin(empId, hashedPassword);

        if (loginCreated) {
            logger.info("Employee {} created with temporary password", empId);
            return true;
        } else {
            logger.warn("Employee {} created but login failed", empId);
            return false;
        }
    }

    // ================= VIEW ALL EMPLOYEES (MISSING) =================
    public void viewAllEmployees() {
        logger.info("Fetching all employees");
        adminDAO.viewAllEmployees();
    }

    // ================= RESET EMPLOYEE PASSWORD (MISSING) =================
    public boolean resetEmployeePassword(int empId, String newPassword) {
        logger.info("Resetting password for employee {}", empId);
        String hashed = PasswordConfig.hashPassword(newPassword);
        return adminDAO.resetEmployeePassword(empId, hashed);
    }

    // ================= CREATE LOGIN =================
    public boolean createLogin(int empId, String password) {
        logger.info("Creating login for employee {}", empId);
        String hashed = PasswordConfig.hashPassword(password);
        return adminDAO.createLogin(empId, hashed);
    }

    // ================= CREATE LEAVE BALANCE (MISSING) =================
    public boolean createLeaveBalance(int empId, int cl, int sl, int pl) {
        logger.info("Creating leave balance for employee {}", empId);
        return adminDAO.createLeaveBalance(empId, cl, sl, pl);
    }

    // ================= UPDATE LEAVE BALANCE =================
    public boolean updateLeaveBalance(int empId, int cl, int sl, int pl) {
        logger.info("Updating leave balance for employee {}", empId);
        return adminDAO.updateLeaveBalance(empId, cl, sl, pl);
    }
}