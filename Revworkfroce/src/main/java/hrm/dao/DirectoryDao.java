package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DirectoryDao {

    private static final Logger logger = LogConfig.getLogger(DirectoryDao.class);

    public void viewEmployeeDirectory() {

        String sql = """
                SELECT emp_id, phone, department, designation, role, status
                FROM employee
                ORDER BY emp_id
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            logger.info("Fetching employee directory");

            while (rs.next()) {
                logger.info("Employee -> ID: {}, Phone: {}, Dept: {}, Designation: {}, Role: {}, Status: {}",
                        rs.getInt("emp_id"),
                        rs.getLong("phone"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("role"),
                        rs.getBoolean("status") ? "ACTIVE" : "INACTIVE");
            }

        } catch (Exception e) {
            logger.error("Error fetching employee directory", e);
        }
    }
}
