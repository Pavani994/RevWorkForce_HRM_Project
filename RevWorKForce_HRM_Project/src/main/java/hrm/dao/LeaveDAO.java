package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LeaveDAO {

    private static final Logger logger = LogConfig.getLogger(LeaveDAO.class);
    private HolidayDAO holidayDAO = new HolidayDAO();

    public void viewLeaveBalance(int empId) {

        String sql = "SELECT cl, sl, pl FROM leave_balance WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Leave Balance for empId {} -> CL: {}, SL: {}, PL: {}",
                        empId,
                        rs.getInt("cl"),
                        rs.getInt("sl"),
                        rs.getInt("pl"));
            } else {
                logger.warn("No leave balance record found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching leave balance for empId {}", empId, e);
        }
    }

    public boolean applyLeave(int empId, String fromDate, String toDate, String type, String reason) {

        // Holiday validation
        if (holidayDAO.isHoliday(fromDate) || holidayDAO.isHoliday(toDate)) {
            logger.warn("Leave application rejected for empId {} - holiday conflict between {} and {}", empId, fromDate, toDate);
            return false;
        }

        String sql = """
                INSERT INTO leave_request(emp_id, from_date, to_date, leave_type, reason, status, applied_date)
                VALUES (?, ?, ?, ?, ?, 'pending', CURDATE())
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, fromDate);
            ps.setString(3, toDate);
            ps.setString(4, type.toLowerCase());
            ps.setString(5, reason);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Leave applied by empId {} from {} to {} - {}", empId, fromDate, toDate,
                    success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error applying leave for empId {}", empId, e);
        }

        return false;
    }

    public void viewMyLeaves(int empId) {

        String sql = """
                SELECT leave_id, from_date, to_date, leave_type, reason, status, manager_comment, applied_date
                FROM leave_request
                WHERE emp_id=?
                ORDER BY leave_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching leave requests for empId {}", empId);

            boolean found = false;
            while (rs.next()) {
                found = true;

                logger.info("Leave -> ID: {}, From: {}, To: {}, Type: {}, Status: {}",
                        rs.getInt("leave_id"),
                        rs.getDate("from_date"),
                        rs.getDate("to_date"),
                        rs.getString("leave_type"),
                        rs.getString("status"));

                logger.debug("Reason: {}, Manager Comment: {}, Applied Date: {}",
                        rs.getString("reason"),
                        rs.getString("manager_comment"),
                        rs.getDate("applied_date"));
            }

            if (!found) {
                logger.info("No leave requests found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching leave requests for empId {}", empId, e);
        }
    }

    public boolean cancelPendingLeave(int empId, int leaveId) {

        String sql = """
                UPDATE leave_request
                SET status='cancelled'
                WHERE leave_id=? AND emp_id=? AND status='pending'
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leaveId);
            ps.setInt(2, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Cancel leave request {} for empId {} - {}", leaveId, empId,
                    success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error cancelling leave {} for empId {}", leaveId, empId, e);
        }

        return false;
    }
}
