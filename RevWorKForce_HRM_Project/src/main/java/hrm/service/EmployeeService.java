package hrm.service;

import hrm.dao.EmployeeDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public void viewProfile(int empId) {
        logger.info("Viewing profile for employee ID: {}", empId);
        employeeDAO.viewProfile(empId);
    }

    public boolean updateProfile(int empId, long phone, String address, long emergency) {
        logger.info("Updating profile for employee ID: {}", empId);
        boolean status = employeeDAO.updateProfile(empId, phone, address, emergency);

        if (status) {
            logger.info("Profile updated successfully for employee ID: {}", empId);
        } else {
            logger.warn("Profile update failed for employee ID: {}", empId);
        }
        return status;
    }

    public boolean changePassword(int empId, String oldPassword, String newPassword) {

        if (newPassword == null || newPassword.length() < 6) {
            logger.error("Password change failed for employee ID: {} - New password must be at least 6 characters", empId);
            return false;
        }

        logger.info("Attempting password change for employee ID: {}", empId);
        boolean status = employeeDAO.changePassword(empId, oldPassword, newPassword);

        if (status) {
            logger.info("Password changed successfully for employee ID: {}", empId);
        } else {
            logger.warn("Password change failed for employee ID: {} - Old password may be incorrect", empId);
        }

        return status;
    }
}
