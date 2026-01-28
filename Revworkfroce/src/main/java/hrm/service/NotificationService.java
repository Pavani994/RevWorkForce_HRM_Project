package hrm.service;

import hrm.dao.NotificationDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    private final NotificationDao notificationDAO = new NotificationDao();

    public void viewUnreadNotifications(int empId) {
        logger.info("Fetching unread notifications for employee {}", empId);
        notificationDAO.viewUnreadNotifications(empId);
    }

    public boolean markNotificationAsRead(int notificationId) {

        logger.info("Attempting to mark notification {} as read", notificationId);

        if (notificationId <= 0) {
            logger.error("Invalid notification ID {} provided", notificationId);
            return false;
        }

        boolean status = notificationDAO.markAsRead(notificationId);

        if (status) {
            logger.info("Notification {} marked as read successfully", notificationId);
        } else {
            logger.warn("Failed to mark notification {} as read", notificationId);
        }

        return status;
    }

    public int getUnreadCount(int empId) {
        logger.info("Fetching unread notification count for employee {}", empId);
        int count = notificationDAO.getUnreadCount(empId);
        logger.info("Employee {} has {} unread notifications", empId, count);
        return count;
    }
}
