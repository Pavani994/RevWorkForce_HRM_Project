package hrm.service;

import hrm.dao.LeaveDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class LeaveServiceTest {

    private LeaveDao leaveDAO;
    private LeaveService leaveService;

    @BeforeEach
    void setUp() {
        // create mock DAO
        leaveDAO = Mockito.mock(LeaveDao.class);

        // create service
        leaveService = new LeaveService();

        // inject mock DAO using reflection
        try {
            var field = LeaveService.class.getDeclaredField("leaveDAO");
            field.setAccessible(true);
            field.set(leaveService, leaveDAO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW LEAVE BALANCE =================

    @Test
    void testViewLeaveBalance() {

        leaveService.viewLeaveBalance(101);

        verify(leaveDAO).viewLeaveBalance(101);
    }

    // ================= VIEW MY LEAVES =================

    @Test
    void testViewMyLeaves() {

        leaveService.viewMyLeaves(101);

        verify(leaveDAO).viewMyLeaves(101);
    }

    // ================= APPLY LEAVE =================

    @Test
    void testApplyLeave_Success() {

        when(leaveDAO.applyLeave(101, "2024-12-01", "2024-12-03", "cl", "Vacation"))
                .thenReturn(true);

        boolean result = leaveService.applyLeaveService(
                101, "2024-12-01", "2024-12-03", "CL", "Vacation"
        );

        assertTrue(result);
        verify(leaveDAO).applyLeave(101, "2024-12-01", "2024-12-03", "cl", "Vacation");
    }

    @Test
    void testApplyLeave_EmptyDates() {

        boolean result = leaveService.applyLeaveService(
                101, "", "", "CL", "Vacation"
        );

        assertFalse(result);

        verify(leaveDAO, never())
                .applyLeave(anyInt(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testApplyLeave_InvalidType() {

        boolean result = leaveService.applyLeaveService(
                101, "2024-12-01", "2024-12-02", "EL", "Reason"
        );

        assertFalse(result);

        verify(leaveDAO, never())
                .applyLeave(anyInt(), anyString(), anyString(), anyString(), anyString());
    }

    // ================= CANCEL LEAVE =================

    @Test
    void testCancelPendingLeave_Success() {

        when(leaveDAO.cancelPendingLeave(101, 5))
                .thenReturn(true);

        boolean result = leaveService.cancelPendingLeave(101, 5);

        assertTrue(result);
        verify(leaveDAO).cancelPendingLeave(101, 5);
    }

    @Test
    void testCancelPendingLeave_InvalidLeaveId() {

        boolean result = leaveService.cancelPendingLeave(101, 0);

        assertFalse(result);

        verify(leaveDAO, never())
                .cancelPendingLeave(anyInt(), anyInt());
    }
}
