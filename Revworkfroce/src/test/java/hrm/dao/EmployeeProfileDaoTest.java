package hrm.dao;

import hrm.config.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EmployeeProfileDaoTest {

    // ================= viewProfile =================
    @Test
    void testViewProfile_Found() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            // simulate employee found
            when(rs.next()).thenReturn(true);
            when(rs.getInt("emp_id")).thenReturn(101);
            when(rs.getLong("phone")).thenReturn(9876543210L);
            when(rs.getString("address")).thenReturn("Chennai");
            when(rs.getLong("emergency_contact")).thenReturn(9999999999L);
            when(rs.getDate("dob")).thenReturn(java.sql.Date.valueOf("1990-01-01"));
            when(rs.getString("department")).thenReturn("IT");
            when(rs.getString("designation")).thenReturn("Developer");
            when(rs.getDate("joining_date")).thenReturn(java.sql.Date.valueOf("2020-01-01"));
            when(rs.getInt("manager_id")).thenReturn(0);
            when(rs.getString("role")).thenReturn("EMPLOYEE");
            when(rs.getBoolean("status")).thenReturn(true);

            EmployeeProfileDao dao = new EmployeeProfileDao();
            dao.viewProfile(101); // just check it runs
        }
    }

    @Test
    void testViewProfile_NotFound() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            // simulate employee not found
            when(rs.next()).thenReturn(false);

            EmployeeProfileDao dao = new EmployeeProfileDao();
            dao.viewProfile(999); // just check it runs
        }
    }

    // ================= updateProfile =================
    @Test
    void testUpdateProfile_Success() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {
            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1); // simulate success

            EmployeeProfileDao dao = new EmployeeProfileDao();
            boolean result = dao.updateProfile(101, 9876543210L, "Chennai", 9999999999L);

            assertTrue(result);
            verify(ps).executeUpdate();
        }
    }

    @Test
    void testUpdateProfile_Failure() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {
            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(0); // simulate failure

            EmployeeProfileDao dao = new EmployeeProfileDao();
            boolean result = dao.updateProfile(101, 9876543210L, "Chennai", 9999999999L);

            assertFalse(result);
        }
    }
}
