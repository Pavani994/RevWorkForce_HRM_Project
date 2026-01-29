package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NotificationDAO {

    private static final Logger logger = LogConfig.getLogger(NotificationDAO.class);

    public boolean addNotification(int empId, String message, String type) {

        String sql = """
                INSERT INTO notification(emp_id, message, type, is_read)
                VALUES (?, ?, ?, 0)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, message);
            ps.setString(3, type);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Notification created for empId {} | Type: {} | Status: {}", empId, type,
                    success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error adding notification for empId {}", empId, e);
        }

        return false;
    }

    public void viewUnreadNotifications(int empId) {

        String sql = """
                SELECT notification_id, message, type
                FROM notification
                WHERE emp_id=? AND is_read=0
                ORDER BY notification_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching unread notifications for empId {}", empId);

            boolean found = false;
            while (rs.next()) {
                found = true;
                logger.info("Notification -> ID: {}, Type: {}, Message: {}",
                        rs.getInt("notification_id"),
                        rs.getString("type"),
                        rs.getString("message"));
            }

            if (!found) {
                logger.info("No unread notifications for empId {}", empId);
            }

        } catch (Exception e) {
            logger.error("Error fetching unread notifications for empId {}", empId, e);
        }
    }

    public boolean markAsRead(int notificationId) {

        String sql = "UPDATE notification SET is_read=1 WHERE notification_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            boolean success = ps.executeUpdate() > 0;

            logger.info("Mark notification {} as read - {}", notificationId,
                    success ? "SUCCESS" : "FAILED");

            return success;

        } catch (Exception e) {
            logger.error("Error marking notification {} as read", notificationId, e);
        }

        return false;
    }

    public int getUnreadCount(int empId) {

        String sql = "SELECT COUNT(*) AS cnt FROM notification WHERE emp_id=? AND is_read=0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int count = rs.getInt("cnt");
                logger.debug("Unread notification count for empId {} -> {}", empId, count);
                return count;
            }

        } catch (Exception e) {
            logger.error("Error counting unread notifications for empId {}", empId, e);
        }

        return 0;
    }
}
