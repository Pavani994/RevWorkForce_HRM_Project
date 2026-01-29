package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.PasswordConfig;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EmployeeDAOTest {

    // ================= LOGIN SUCCESS =================
    @Test
    void testLogin_Success() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true);
            when(rs.getString("password"))
                    .thenReturn(PasswordConfig.hashPassword("pass123"));
            when(rs.getString("role")).thenReturn("EMPLOYEE");

            EmployeeDAO dao = new EmployeeDAO();

            String role = dao.login(101, "pass123");

            assertEquals("EMPLOYEE", role);
        }
    }

    // ================= LOGIN FAILURE (WRONG PASSWORD) =================
    @Test
    void testLogin_WrongPassword() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true);
            when(rs.getString("password"))
                    .thenReturn(PasswordConfig.hashPassword("correct123"));

            EmployeeDAO dao = new EmployeeDAO();

            String role = dao.login(101, "wrong123");

            assertNull(role);
        }
    }

    // ================= UPDATE PROFILE =================
    @Test
    void testUpdateProfile_Success() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            EmployeeDAO dao = new EmployeeDAO();

            boolean result = dao.updateProfile(
                    101, 9876543210L, "Chennai", 9999999999L
            );

            assertTrue(result);
            verify(ps).executeUpdate();
        }
    }

    // ================= CHANGE PASSWORD =================
    @Test
    void testChangePassword_Success() throws Exception {

        Connection con = mock(Connection.class);
        PreparedStatement ps1 = mock(PreparedStatement.class);
        PreparedStatement ps2 = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection).thenReturn(con);

            when(con.prepareStatement(anyString()))
                    .thenReturn(ps1)
                    .thenReturn(ps2);

            when(ps1.executeQuery()).thenReturn(rs);
            when(rs.next()).thenReturn(true);
            when(rs.getString("password"))
                    .thenReturn(PasswordConfig.hashPassword("old123"));

            when(ps2.executeUpdate()).thenReturn(1);

            EmployeeDAO dao = new EmployeeDAO();

            boolean result = dao.changePassword(
                    101, "old123", "new12345"
            );

            assertTrue(result);
        }
    }
}
