package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HolidayDao {

    private static final Logger logger = LogConfig.getLogger(HolidayDao.class);

    // Add holiday with admin reference
    public boolean addHoliday(String holidayDate, String holidayName, int adminId) {

        String sql = "INSERT INTO holiday(holiday_date, holiday_name, created_by) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, holidayDate);
            ps.setString(2, holidayName);
            ps.setInt(3, adminId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Add holiday '{}' on {} by admin {} - {}", holidayName, holidayDate, adminId,
                    success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error adding holiday '{}' on {} by admin {}", holidayName, holidayDate, adminId, e);
        }

        return false;
    }

    // View all holidays
    public void viewHolidays() {

        String sql = """
                SELECT holiday_date, holiday_name
                FROM holiday
                ORDER BY holiday_date
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            logger.info("Fetching company holiday calendar");

            boolean found = false;
            while (rs.next()) {
                found = true;
                logger.info("Holiday -> Date: {}, Name: {}",
                        rs.getDate("holiday_date"),
                        rs.getString("holiday_name"));
            }

            if (!found) {
                logger.info("No holidays found in calendar");
            }

        } catch (Exception e) {
            logger.error("Error fetching holidays", e);
        }
    }

    // Check if a given date is a holiday
    public boolean isHoliday(String date) {

        String sql = "SELECT 1 FROM holiday WHERE holiday_date = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, date);
            ResultSet rs = ps.executeQuery();

            boolean isHoliday = rs.next();
            logger.debug("Holiday check for date {} -> {}", date, isHoliday);
            return isHoliday;

        } catch (Exception e) {
            logger.error("Error checking holiday for date {}", date, e);
        }

        return false;
    }
}
