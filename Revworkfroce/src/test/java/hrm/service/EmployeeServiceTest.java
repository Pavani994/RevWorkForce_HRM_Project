package hrm.service;

import hrm.dao.EmployeeDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EmployeeServiceTest {

    private EmployeeDao employeeDAO;
    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        // create mock DAO
        employeeDAO = Mockito.mock(EmployeeDao.class);

        // create service object
        employeeService = new EmployeeService();

        // inject mock DAO into service (simple reflection)
        try {
            var field = EmployeeService.class.getDeclaredField("employeeDAO");
            field.setAccessible(true);
            field.set(employeeService, employeeDAO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testViewProfile() {

        // no return value, just verify method call
        employeeService.viewProfile(101);

        verify(employeeDAO).viewProfile(101);
    }

    @Test
    void testUpdateProfile_Success() {

        when(employeeDAO.updateProfile(101, 9876543210L, "Chennai", 9999999999L))
                .thenReturn(true);

        boolean result = employeeService.updateProfile(
                101, 9876543210L, "Chennai", 9999999999L
        );

        assertTrue(result);
        verify(employeeDAO).updateProfile(101, 9876543210L, "Chennai", 9999999999L);
    }

    @Test
    void testUpdateProfile_Failure() {

        when(employeeDAO.updateProfile(anyInt(), anyLong(), anyString(), anyLong()))
                .thenReturn(false);

        boolean result = employeeService.updateProfile(
                101, 9876543210L, "Delhi", 8888888888L
        );

        assertFalse(result);
        verify(employeeDAO).updateProfile(anyInt(), anyLong(), anyString(), anyLong());
    }

    @Test
    void testChangePassword_Success() {

        when(employeeDAO.changePassword(101, "oldPass", "newPass123"))
                .thenReturn(true);

        boolean result = employeeService.changePassword(
                101, "oldPass", "newPass123"
        );

        assertTrue(result);
        verify(employeeDAO).changePassword(101, "oldPass", "newPass123");
    }

    @Test
    void testChangePassword_InvalidNewPassword() {

        boolean result = employeeService.changePassword(
                101, "oldPass", "123"
        );

        assertFalse(result);

        // DAO should NOT be called
        verify(employeeDAO, never())
                .changePassword(anyInt(), anyString(), anyString());
    }
}
