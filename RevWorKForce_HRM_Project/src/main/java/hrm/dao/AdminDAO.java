package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.PasswordConfig;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    private static final Logger logger = LogConfig.getLogger(AdminDAO.class);

    // Add employee (ONLY employee table)
    public boolean addEmployee(int empId, long phone, String address, long emergency,
                               String dob, String dept, String desig,
                               String joinDate, int managerId, String role) {

        String sql = """
                INSERT INTO employee(emp_id, phone, address, emergency_contact, dob,
                                     department, designation, joining_date, manager_id, role, status)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setLong(2, phone);
            ps.setString(3, address);
            ps.setLong(4, emergency);
            ps.setString(5, dob);
            ps.setString(6, dept);
            ps.setString(7, desig);
            ps.setString(8, joinDate);

            if (managerId == 0)
                ps.setNull(9, java.sql.Types.INTEGER);
            else
                ps.setInt(9, managerId);

            ps.setString(10, role.toLowerCase());

            boolean success = ps.executeUpdate() > 0;
            logger.info("Add employee {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error adding employee {}", empId, e);
        }
        return false;
    }

    // Create login with HASHED password
    public boolean createLogin(int empId, String hashedPassword) {

        String sql = "INSERT INTO login(emp_id, password) VALUES(?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, hashedPassword);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Create login for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error creating login for empId {}", empId, e);
        }
        return false;
    }

    public void viewAllEmployees() {

        String sql = "SELECT emp_id, department, designation, role, status FROM employee ORDER BY emp_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            logger.info("Fetching all employees");

            while (rs.next()) {
                logger.info("Employee -> ID: {}, Dept: {}, Desig: {}, Role: {}, Status: {}",
                        rs.getInt("emp_id"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getString("role"),
                        rs.getBoolean("status") ? "ACTIVE" : "INACTIVE");
            }

        } catch (Exception e) {
            logger.error("Error fetching employees", e);
        }
    }

    public boolean createLeaveBalance(int empId, int cl, int sl, int pl) {

        String sql = "INSERT INTO leave_balance(emp_id, cl, sl, pl) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setInt(2, cl);
            ps.setInt(3, sl);
            ps.setInt(4, pl);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Create leave balance for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error creating leave balance for empId {}", empId, e);
        }
        return false;
    }

    public boolean updateLeaveBalance(int empId, int cl, int sl, int pl) {

        String sql = "UPDATE leave_balance SET cl=?, sl=?, pl=? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, cl);
            ps.setInt(2, sl);
            ps.setInt(3, pl);
            ps.setInt(4, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Update leave balance for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error updating leave balance for empId {}", empId, e);
        }
        return false;
    }

    public boolean resetEmployeePassword(int empId, String newPassword) {

        String sql = "UPDATE login SET password=? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String hashed = PasswordConfig.hashPassword(newPassword);

            ps.setString(1, hashed);
            ps.setInt(2, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Password reset for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error resetting password for empId {}", empId, e);
        }

        return false;
    }
}
