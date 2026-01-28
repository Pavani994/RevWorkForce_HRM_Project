package hrm.service;

import hrm.dao.HolidayDao;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HolidayService {

    private static final Logger logger = LoggerFactory.getLogger(HolidayService.class);

    private HolidayDao holidayDAO = new HolidayDao();

    public boolean addHoliday(String date, String name, int adminId) {

        logger.info("Admin {} attempting to add holiday: {} on {}", adminId, name, date);

        if (date == null || date.isBlank()) {
            logger.error("Holiday creation failed - Date cannot be empty (Admin ID: {})", adminId);
            return false;
        }

        if (name == null || name.isBlank()) {
            logger.error("Holiday creation failed - Name cannot be empty (Admin ID: {})", adminId);
            return false;
        }

        boolean status = holidayDAO.addHoliday(date, name, adminId);

        if (status) {
            logger.info("Holiday '{}' added successfully on {} by admin {}", name, date, adminId);
        } else {
            logger.warn("Failed to add holiday '{}' on {} by admin {}", name, date, adminId);
        }

        return status;
    }

    public void viewHolidays() {
        logger.info("Fetching list of all holidays");
        holidayDAO.viewHolidays();
    }
}
