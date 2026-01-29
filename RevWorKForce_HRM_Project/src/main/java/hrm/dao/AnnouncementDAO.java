package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AnnouncementDAO {

    private static final Logger logger = LogConfig.getLogger(AnnouncementDAO.class);

    // Admin adds announcement
    public boolean addAnnouncement(String title, String message, int adminId) {

        String sql = """
                INSERT INTO announcement(title, message, created_by)
                VALUES (?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, message);
            ps.setInt(3, adminId);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Announcement added by admin {} - {}", adminId, success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error adding announcement by admin {}", adminId, e);
        }
        return false;
    }

    // Employee views announcements
    public void viewAnnouncements() {

        String sql = """
                SELECT announcement_id, title, message, created_at
                FROM announcement
                ORDER BY announcement_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            logger.info("Fetching company announcements");

            boolean found = false;
            while (rs.next()) {
                found = true;

                logger.info("Announcement -> ID: {}, Title: {}, Date: {}",
                        rs.getInt("announcement_id"),
                        rs.getString("title"),
                        rs.getTimestamp("created_at"));

                logger.debug("Message: {}", rs.getString("message"));
            }

            if (!found) {
                logger.info("No announcements available");
            }

        } catch (Exception e) {
            logger.error("Error fetching announcements", e);
        }
    }
}
