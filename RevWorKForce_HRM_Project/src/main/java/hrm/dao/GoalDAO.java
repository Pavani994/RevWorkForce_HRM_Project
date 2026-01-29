package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GoalDAO {

    private static final Logger logger = LogConfig.getLogger(GoalDAO.class);

    // ✅ Employee: Add goal
    public boolean addGoal(int empId, String desc, String deadline, String weightage, String metrics) {

        String sql = """
                INSERT INTO goals(emp_id, goal_description, deadline, weightage, success_metrics)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, desc);
            ps.setString(3, deadline);
            ps.setString(4, weightage);
            ps.setString(5, metrics);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Goal added for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error adding goal for empId {}", empId, e);
        }

        return false;
    }

    // ✅ Employee: View my goals
    public void viewMyGoals(int empId) {

        String sql = """
                SELECT goal_id, goal_description, deadline, weightage, success_metrics,
                       status, progress_percent, manager_guidance
                FROM goals
                WHERE emp_id=?
                ORDER BY goal_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching goals for empId {}", empId);

            boolean found = false;
            while (rs.next()) {
                found = true;

                logger.info("Goal -> ID: {}, Desc: {}, Deadline: {}, Weightage: {}, Status: {}, Progress: {}%",
                        rs.getInt("goal_id"),
                        rs.getString("goal_description"),
                        rs.getDate("deadline"),
                        rs.getString("weightage"),
                        rs.getString("status"),
                        rs.getInt("progress_percent"));

                logger.debug("Success Metrics: {}", rs.getString("success_metrics"));
                logger.debug("Manager Guidance: {}", rs.getString("manager_guidance"));
            }

            if (!found) {
                logger.info("No goals found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching goals for empId {}", empId, e);
        }
    }

    // ✅ Employee: Update goal progress
    public boolean updateGoalProgress(int empId, int goalId, int progress, String status) {

        String sql = """
                UPDATE goals
                SET progress_percent=?, status=?
                WHERE goal_id=? AND emp_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, progress);
            ps.setString(2, status);
            ps.setInt(3, goalId);
            ps.setInt(4, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Goal progress update for empId {}, goalId {} - {}", empId, goalId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error updating goal progress for empId {}, goalId {}", empId, goalId, e);
        }

        return false;
    }

    // ✅ Manager: View team goals
    public void viewTeamGoals(int managerId) {

        String sql = """
                SELECT g.goal_id, g.emp_id, g.goal_description, g.deadline,
                       g.status, g.progress_percent, g.manager_guidance
                FROM goals g
                JOIN employee e ON g.emp_id = e.emp_id
                WHERE e.manager_id=?
                ORDER BY g.goal_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching team goals for managerId {}", managerId);

            boolean found = false;
            while (rs.next()) {
                found = true;

                logger.info("Goal -> ID: {}, EmpID: {}, Desc: {}, Deadline: {}, Status: {}, Progress: {}%",
                        rs.getInt("goal_id"),
                        rs.getInt("emp_id"),
                        rs.getString("goal_description"),
                        rs.getDate("deadline"),
                        rs.getString("status"),
                        rs.getInt("progress_percent"));

                logger.debug("Manager Guidance: {}", rs.getString("manager_guidance"));
            }

            if (!found) {
                logger.info("No goals found for managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error fetching team goals for managerId {}", managerId, e);
        }
    }

    // ✅ Manager: Provide guidance
    public boolean provideGuidance(int goalId, String guidance) {

        String sql = "UPDATE goals SET manager_guidance=? WHERE goal_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, guidance);
            ps.setInt(2, goalId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                int empId = getEmpIdByGoalId(goalId, con);

                if (empId != -1) {
                    NotificationDAO notificationDAO = new NotificationDAO();
                    notificationDAO.addNotification(empId,
                            "Manager provided guidance for Goal ID: " + goalId,
                            "PERFORMANCE");
                }

                logger.info("Guidance added for goalId {}", goalId);
                return true;
            }

            logger.warn("Failed to add guidance for goalId {}", goalId);

        } catch (Exception e) {
            logger.error("Error providing guidance for goalId {}", goalId, e);
        }

        return false;
    }

    // helper method
    private int getEmpIdByGoalId(int goalId, Connection con) {

        String sql = "SELECT emp_id FROM goals WHERE goal_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, goalId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("emp_id");
        } catch (Exception e) {
            logger.error("Error fetching empId for goalId {}", goalId, e);
        }

        return -1;
    }
}
