package hrm.service;

import hrm.dao.HolidayDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HolidayServiceTest {

    private HolidayDao holidayDAO;
    private HolidayService holidayService;

    @BeforeEach
    void setUp() {
        // create mock DAO
        holidayDAO = Mockito.mock(HolidayDao.class);

        // create service
        holidayService = new HolidayService();

        // inject mock DAO using reflection
        try {
            var field = HolidayService.class.getDeclaredField("holidayDAO");
            field.setAccessible(true);
            field.set(holidayService, holidayDAO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADD HOLIDAY =================

    @Test
    void testAddHoliday_Success() {

        when(holidayDAO.addHoliday("2024-12-25", "Christmas", 1))
                .thenReturn(true);

        boolean result = holidayService.addHoliday(
                "2024-12-25", "Christmas", 1
        );

        assertTrue(result);
        verify(holidayDAO).addHoliday("2024-12-25", "Christmas", 1);
    }

    @Test
    void testAddHoliday_EmptyDate() {

        boolean result = holidayService.addHoliday(
                "", "New Year", 1
        );

        assertFalse(result);

        verify(holidayDAO, never())
                .addHoliday(anyString(), anyString(), anyInt());
    }

    @Test
    void testAddHoliday_EmptyName() {

        boolean result = holidayService.addHoliday(
                "2025-01-01", "", 1
        );

        assertFalse(result);

        verify(holidayDAO, never())
                .addHoliday(anyString(), anyString(), anyInt());
    }

    // ================= VIEW HOLIDAYS =================

    @Test
    void testViewHolidays() {

        holidayService.viewHolidays();

        verify(holidayDAO).viewHolidays();
    }
}
