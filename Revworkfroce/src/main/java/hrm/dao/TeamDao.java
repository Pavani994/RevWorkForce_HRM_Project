package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeamDao {

    private static final Logger logger = LogConfig.getLogger(TeamDao.class);

    public void viewDirectReportees(int managerId) {

        String sql = """
                SELECT emp_id, department, designation, role, status
                FROM employee
                WHERE manager_id=?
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
                logger.info("Reportee -> ID: {}, Dept: {}, Designation: {}, Role: {}, Status: {}",
                        rs.getInt("emp_id"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("role"),
                        rs.getBoolean("status") ? "ACTIVE" : "INACTIVE");
            }

            if (!found) {
                logger.info("No employees reporting to managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error fetching reportees for managerId {}", managerId, e);
        }
    }

    public void viewMyManager(int empId) {

        String sql = """
                SELECT m.emp_id AS manager_id, m.department, m.designation, m.role
                FROM employee e
                JOIN employee m ON e.manager_id = m.emp_id
                WHERE e.emp_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Manager for empId {} -> ID: {}, Dept: {}, Designation: {}, Role: {}",
                        empId,
                        rs.getInt("manager_id"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("role"));
            } else {
                logger.warn("No manager assigned for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching manager for empId {}", empId, e);
        }
    }
}
