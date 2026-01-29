package hrm.service;

import hrm.dao.AdminDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AdminServiceTest {

    private AdminDAO adminDAO;
    private AdminService adminService;

    @BeforeEach
    void setUp() {
        // Create mock DAO
        adminDAO = Mockito.mock(AdminDAO.class);

        // Inject mock into service using constructor
        adminService = new AdminService(adminDAO);
    }

    @Test
    void testAddEmployee_Success() {

        // mock behavior
        when(adminDAO.addEmployee(
                anyInt(), anyLong(), anyString(), anyLong(), anyString(),
                anyString(), anyString(), anyString(), anyInt(), anyString()
        )).thenReturn(true);

        when(adminDAO.createLogin(anyInt(), anyString()))
                .thenReturn(true);

        boolean result = adminService.addEmployee(
                101, 9876543210L, "Chennai", 9876543000L,
                "1999-01-01", "IT", "Developer",
                "2024-01-01", 1, "EMPLOYEE"
        );

        assertTrue(result);

        verify(adminDAO).addEmployee(
                anyInt(), anyLong(), anyString(), anyLong(), anyString(),
                anyString(), anyString(), anyString(), anyInt(), anyString()
        );

        verify(adminDAO).createLogin(anyInt(), anyString());
    }

    @Test
    void testResetEmployeePassword() {

        when(adminDAO.resetEmployeePassword(anyInt(), anyString()))
                .thenReturn(true);

        boolean result = adminService.resetEmployeePassword(101, "NewPass@123");

        assertTrue(result);

        verify(adminDAO).resetEmployeePassword(anyInt(), anyString());
    }

    @Test
    void testCreateLogin() {

        when(adminDAO.createLogin(anyInt(), anyString()))
                .thenReturn(true);

        boolean result = adminService.createLogin(101, "Welcome@123");

        assertTrue(result);

        verify(adminDAO).createLogin(anyInt(), anyString());
    }

    @Test
    void testCreateLeaveBalance() {

        when(adminDAO.createLeaveBalance(101, 10, 5, 7))
                .thenReturn(true);

        boolean result = adminService.createLeaveBalance(101, 10, 5, 7);

        assertTrue(result);

        verify(adminDAO).createLeaveBalance(101, 10, 5, 7);
    }

    @Test
    void testUpdateLeaveBalance() {

        when(adminDAO.updateLeaveBalance(101, 12, 6, 8))
                .thenReturn(true);

        boolean result = adminService.updateLeaveBalance(101, 12, 6, 8);

        assertTrue(result);

        verify(adminDAO).updateLeaveBalance(101, 12, 6, 8);
    }
}
