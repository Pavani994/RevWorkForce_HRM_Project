package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeProfileDao {

    private static final Logger logger = LogConfig.getLogger(EmployeeProfileDao.class);

    public void viewProfile(int empId) {

        String sql = """
                SELECT emp_id, phone, address, emergency_contact, dob,
                       department, designation, joining_date, manager_id, role, status
                FROM employee
                WHERE emp_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Profile -> ID: {}, Phone: {}, Address: {}, Emergency: {}, DOB: {}, Dept: {}, Desig: {}, Joining: {}, ManagerID: {}, Role: {}, Status: {}",
                        rs.getInt("emp_id"),
                        rs.getLong("phone"),
                        rs.getString("address"),
                        rs.getLong("emergency_contact"),
                        rs.getDate("dob"),
                        rs.getString("department"),
                        rs.getString("designation"),
                        rs.getDate("joining_date"),
                        rs.getInt("manager_id"),
                        rs.getString("role"),
                        rs.getBoolean("status") ? "ACTIVE" : "INACTIVE");
            } else {
                logger.warn("Employee profile not found for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching profile for empId {}", empId, e);
        }
    }

    public boolean updateProfile(int empId, long phone, String address, long emergencyContact) {

        String sql = """
                UPDATE employee
                SET phone=?, address=?, emergency_contact=?
                WHERE emp_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, phone);
            ps.setString(2, address);
            ps.setLong(3, emergencyContact);
            ps.setInt(4, empId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Employee profile update for empId {} - {}", empId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error updating profile for empId {}", empId, e);
        }

        return false;
    }
}
