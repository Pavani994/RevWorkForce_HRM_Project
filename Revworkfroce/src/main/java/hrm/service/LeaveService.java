package hrm.service;

import hrm.dao.LeaveDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LeaveService {

    private static final Logger logger = LoggerFactory.getLogger(LeaveService.class);

    private final LeaveDao leaveDAO = new LeaveDao();

    public void viewLeaveBalance(int empId) {
        logger.info("Fetching leave balance for employee {}", empId);
        leaveDAO.viewLeaveBalance(empId);
    }

    public void viewMyLeaves(int empId) {
        logger.info("Fetching leave history for employee {}", empId);
        leaveDAO.viewMyLeaves(empId);
    }

    public boolean applyLeaveService(int empId, String from, String to, String type, String reason) {

        logger.info("Employee {} applying for leave from {} to {}", empId, from, to);

        if (from == null || from.isBlank() || to == null || to.isBlank()) {
            logger.error("Leave application failed for employee {} - Dates cannot be empty", empId);
            return false;
        }

        if (type == null || type.isBlank()) {
            logger.error("Leave application failed for employee {} - Leave type cannot be empty", empId);
            return false;
        }

        type = type.toLowerCase();

        if (!(type.equals("cl") || type.equals("sl") || type.equals("pl"))) {
            logger.error("Invalid leave type '{}' provided by employee {}", type, empId);
            return false;
        }

        if (reason == null || reason.isBlank()) {
            logger.error("Leave application failed for employee {} - Reason cannot be empty", empId);
            return false;
        }

        boolean status = leaveDAO.applyLeave(empId, from, to, type, reason);

        if (status) {
            logger.info("Leave applied successfully for employee {} from {} to {}", empId, from, to);
        } else {
            logger.warn("Leave application failed at DAO level for employee {}", empId);
        }

        return status;
    }

    public boolean cancelPendingLeave(int empId, int leaveId) {

        logger.info("Employee {} attempting to cancel leave ID {}", empId, leaveId);

        if (leaveId <= 0) {
            logger.error("Invalid leave ID {} provided by employee {}", leaveId, empId);
            return false;
        }

        boolean status = leaveDAO.cancelPendingLeave(empId, leaveId);

        if (status) {
            logger.info("Leave ID {} cancelled successfully for employee {}", leaveId, empId);
        } else {
            logger.warn("Failed to cancel leave ID {} for employee {}", leaveId, empId);
        }

        return status;
    }
}
