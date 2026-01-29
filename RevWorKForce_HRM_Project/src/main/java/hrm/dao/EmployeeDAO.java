package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.PasswordConfig;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    private static final Logger logger = LogConfig.getLogger(EmployeeDAO.class);

    // ================= LOGIN =================
    public String login(int empId, String password) {

        String sql = """
            SELECT e.role, l.password
            FROM employee e
            JOIN login l ON e.emp_id = l.emp_id
            WHERE e.emp_id = ? AND e.status = 1
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");

                if (PasswordConfig.checkPassword(password, hashedPassword)) {
                    String role = rs.getString("role");
                    logger.info("Login SUCCESS for empId {} with role {}", empId, role);
                    return role;
                } else {
                    logger.warn("Login FAILED for empId {} - incorrect password", empId);
                }
            } else {
                logger.warn("Login FAILED - empId {} not found or inactive", empId);
            }

        } catch (Exception e) {
            logger.error("Error during login for empId {}", empId, e);
        }

        return null;
    }

    // ================= VIEW PROFILE =================
    public void viewProfile(int empId) {

        String sql = """
            SELECT emp_id, phone, address, emergency_contact, department, designation, manager_id
            FROM employee
            WHERE emp_id=?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Profile -> ID: {}, Phone: {}, Address: {}, Emergency: {}, Dept: {}, Desig: {}, ManagerID: {}",
                        rs.getInt("emp_id"),
                        rs.getLong("phone"),
                        rs.getString("address"),
                        rs.getLong("emergency_contact"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getInt("manager_id"));
            } else {
                logger.warn("Profile not found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching profile for empId {}", empId, e);
        }
    }

    // ================= UPDATE PROFILE =================
    public boolean updateProfile(int empId, long phone, String address, long emergency) {

        String sql = """
            UPDATE employee
            SET phone=?, address=?, emergency_contact=?
            WHERE emp_id=?
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, phone);
            ps.setString(2, address);
            ps.setLong(3, emergency);
            ps.setInt(4, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Profile update for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error updating profile for empId {}", empId, e);
        }

        return false;
    }

    // ================= CHANGE PASSWORD =================
    public boolean changePassword(int empId, String oldPassword, String newPassword) {

        String getSql = "SELECT password FROM login WHERE emp_id=?";
        String updateSql = "UPDATE login SET password=? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(getSql)) {

            ps1.setInt(1, empId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                String currentHashed = rs.getString("password");

                if (!PasswordConfig.checkPassword(oldPassword, currentHashed)) {
                    logger.warn("Password change FAILED for empId {} - old password incorrect", empId);
                    return false;
                }

                try (PreparedStatement ps2 = con.prepareStatement(updateSql)) {
                    String newHashed = PasswordConfig.hashPassword(newPassword);
                    ps2.setString(1, newHashed);
                    ps2.setInt(2, empId);

                    boolean success = ps2.executeUpdate() > 0;
                    logger.info("Password change for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
                    return success;
                }
            } else {
                logger.warn("Password change FAILED - login record not found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error changing password for empId {}", empId, e);
        }

        return false;
    }
}
