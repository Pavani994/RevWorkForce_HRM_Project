package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ManagerDAO {

    private static final Logger logger = LogConfig.getLogger(ManagerDAO.class);

    // ================= TEAM ATTENDANCE SUMMARY =================
    public void viewTeamAttendanceSummary(int managerId) {

        String sql = """
        SELECT e.emp_id, e.department, e.designation, e.joining_date,
               IFNULL(SUM(DATEDIFF(lr.to_date, lr.from_date) + 1), 0) AS leave_days
        FROM employee e
        LEFT JOIN leave_request lr 
               ON e.emp_id = lr.emp_id AND lr.status = 'approved'
        WHERE e.manager_id = ? AND e.status = 1
        GROUP BY e.emp_id, e.department, e.designation, e.joining_date
        ORDER BY e.emp_id
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Generating team attendance summary for managerId {}", managerId);

            boolean found = false;

            while (rs.next()) {
                found = true;

                int empId = rs.getInt("emp_id");
                String dept = rs.getString("department");
                String desig = rs.getString("designation");
                LocalDate joiningDate = rs.getDate("joining_date").toLocalDate();
                int leaveDays = rs.getInt("leave_days");

                long totalDaysWorked = ChronoUnit.DAYS.between(joiningDate, LocalDate.now()) + 1;
                long presentDays = Math.max(totalDaysWorked - leaveDays, 0);

                logger.info("Attendance -> EmpID: {}, Dept: {}, Desig: {}, LeaveDays: {}, PresentDays: {}",
                        empId, dept, desig, leaveDays, presentDays);
            }

            if (!found) {
                logger.info("No team members found for managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error generating team attendance summary for managerId {}", managerId, e);
        }
    }

    // ================= DIRECT REPORTEES =================
    public void viewDirectReportees(int managerId) {

        String sql = """
                SELECT emp_id, department, designation
                FROM employee
                WHERE manager_id = ? AND status = 1
                ORDER BY emp_id
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching direct reportees for managerId {}", managerId);

            boolean found = false;
            while (rs.next()) {
                found = true;
                logger.info("Reportee -> EmpID: {}, Dept: {}, Designation: {}",
                        rs.getInt("emp_id"),
                        rs.getString("department"),
                        rs.getString("designation"));
            }

            if (!found) {
                logger.info("No employees reporting to managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error fetching reportees for managerId {}", managerId, e);
        }
    }

    // ================= TEAM LEAVE REQUESTS =================
    public void viewTeamLeaveRequests(int managerId) {

        String sql = """
                SELECT lr.leave_id, lr.emp_id, lr.from_date, lr.to_date, lr.leave_type,
                       lr.reason, lr.status, lr.applied_date
                FROM leave_request lr
                JOIN employee e ON lr.emp_id = e.emp_id
                WHERE e.manager_id = ?
                ORDER BY lr.leave_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching team leave requests for managerId {}", managerId);

            boolean found = false;
            while (rs.next()) {
                found = true;
                logger.info("LeaveRequest -> ID: {}, EmpID: {}, From: {}, To: {}, Type: {}, Status: {}",
                        rs.getInt("leave_id"),
                        rs.getInt("emp_id"),
                        rs.getDate("from_date"),
                        rs.getDate("to_date"),
                        rs.getString("leave_type"),
                        rs.getString("status"));
            }

            if (!found) {
                logger.info("No team leave requests found for managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error fetching leave requests for managerId {}", managerId, e);
        }
    }

    // ================= APPROVE / REJECT LEAVE =================
    public boolean updateLeaveStatus(int leaveId, String status, String comment) {

        String updateSql = "UPDATE leave_request SET status=?, manager_comment=? WHERE leave_id=?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                ps.setString(1, status.toLowerCase());
                ps.setString(2, comment);
                ps.setInt(3, leaveId);

                if (ps.executeUpdate() == 0) {
                    con.rollback();
                    logger.warn("Leave status update failed for leaveId {}", leaveId);
                    return false;
                }
            }

            int empId;
            String leaveType;
            LocalDate fromDate;
            LocalDate toDate;

            try (PreparedStatement ps = con.prepareStatement(
                    "SELECT emp_id, leave_type, from_date, to_date FROM leave_request WHERE leave_id=?")) {

                ps.setInt(1, leaveId);
                ResultSet rs = ps.executeQuery();

                if (!rs.next()) {
                    con.rollback();
                    return false;
                }

                empId = rs.getInt("emp_id");
                leaveType = rs.getString("leave_type");
                fromDate = rs.getDate("from_date").toLocalDate();
                toDate = rs.getDate("to_date").toLocalDate();
            }

            if (status.equalsIgnoreCase("approved")) {

                long days = ChronoUnit.DAYS.between(fromDate, toDate) + 1;
                String col = leaveType.equalsIgnoreCase("cl") ? "cl"
                        : leaveType.equalsIgnoreCase("sl") ? "sl" : "pl";

                int currentBalance = 0;
                try (PreparedStatement ps = con.prepareStatement(
                        "SELECT " + col + " FROM leave_balance WHERE emp_id=?")) {
                    ps.setInt(1, empId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) currentBalance = rs.getInt(1);
                }

                if (currentBalance < days) {
                    logger.warn("Insufficient leave balance for empId {} (needed {}, available {})",
                            empId, days, currentBalance);
                    con.rollback();
                    return false;
                }

                try (PreparedStatement ps = con.prepareStatement(
                        "UPDATE leave_balance SET " + col + " = " + col + " - ? WHERE emp_id=?")) {
                    ps.setLong(1, days);
                    ps.setInt(2, empId);
                    ps.executeUpdate();
                }
            }

            NotificationDAO notificationDAO = new NotificationDAO();
            notificationDAO.addNotification(
                    empId,
                    "Your leave request (LeaveID: " + leaveId + ") is " + status.toUpperCase(),
                    "LEAVE"
            );

            con.commit();
            logger.info("Leave {} processed with status {} for empId {}", leaveId, status, empId);
            return true;

        } catch (Exception e) {
            logger.error("Error updating leave status for leaveId {}", leaveId, e);
        }

        return false;
    }

    // ================= TEAM GOALS =================
    public void viewTeamGoals(int managerId) {

        String sql = """
                SELECT g.goal_id, g.emp_id, g.goal_description, g.deadline, g.status
                FROM goals g
                JOIN employee e ON g.emp_id = e.emp_id
                WHERE e.manager_id = ?
                ORDER BY g.goal_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching team goals for managerId {}", managerId);

            while (rs.next()) {
                logger.info("Goal -> ID: {}, EmpID: {}, Desc: {}, Deadline: {}, Status: {}",
                        rs.getInt("goal_id"),
                        rs.getInt("emp_id"),
                        rs.getString("goal_description"),
                        rs.getDate("deadline"),
                        rs.getString("status"));
            }

        } catch (Exception e) {
            logger.error("Error fetching team goals for managerId {}", managerId, e);
        }
    }

    // ================= GOAL GUIDANCE =================
    public boolean provideGoalGuidance(int goalId, String guidance) {

        String sql = "UPDATE goals SET manager_guidance = ? WHERE goal_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, guidance);
            ps.setInt(2, goalId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Manager guidance update for goalId {} - {}", goalId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error updating guidance for goalId {}", goalId, e);
        }

        return false;
    }
}
