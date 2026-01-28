package hrm.dao;

import hrm.config.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ManagerDaoTest {

    // ================= viewTeamAttendanceSummary =================
    @Test
    void testViewTeamAttendanceSummary() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> dbMock = mockStatic(DBConnection.class)) {
            dbMock.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);
            when(rs.getInt("emp_id")).thenReturn(101);
            when(rs.getString("department")).thenReturn("IT");
            when(rs.getString("designation")).thenReturn("Developer");
            when(rs.getDate("joining_date")).thenReturn(java.sql.Date.valueOf("2020-01-01"));
            when(rs.getInt("leave_days")).thenReturn(5);

            ManagerDao dao = new ManagerDao();
            dao.viewTeamAttendanceSummary(1); // ensure runs
        }
    }

    // ================= viewDirectReportees =================
    @Test
    void testViewDirectReportees() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> dbMock = mockStatic(DBConnection.class)) {
            dbMock.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);
            when(rs.getInt("emp_id")).thenReturn(102);
            when(rs.getString("department")).thenReturn("HR");
            when(rs.getString("designation")).thenReturn("Executive");

            ManagerDao dao = new ManagerDao();
            dao.viewDirectReportees(1);
        }
    }

    // ================= viewTeamGoals =================
    @Test
    void testViewTeamGoals() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);
        ResultSet rs = mock(ResultSet.class);

        try (MockedStatic<DBConnection> dbMock = mockStatic(DBConnection.class)) {
            dbMock.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeQuery()).thenReturn(rs);

            when(rs.next()).thenReturn(true, false);
            when(rs.getInt("goal_id")).thenReturn(201);
            when(rs.getInt("emp_id")).thenReturn(101);
            when(rs.getString("goal_description")).thenReturn("Finish Project X");
            when(rs.getDate("deadline")).thenReturn(java.sql.Date.valueOf("2026-12-31"));
            when(rs.getString("status")).thenReturn("IN_PROGRESS");

            ManagerDao dao = new ManagerDao();
            dao.viewTeamGoals(1);
        }
    }

    // ================= provideGoalGuidance =================
    @Test
    void testProvideGoalGuidance_Success() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> dbMock = mockStatic(DBConnection.class)) {
            dbMock.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(1);

            ManagerDao dao = new ManagerDao();
            boolean result = dao.provideGoalGuidance(201, "Keep up the pace!");
            assertTrue(result);
        }
    }

    @Test
    void testProvideGoalGuidance_Failure() throws Exception {
        Connection con = mock(Connection.class);
        PreparedStatement ps = mock(PreparedStatement.class);

        try (MockedStatic<DBConnection> dbMock = mockStatic(DBConnection.class)) {
            dbMock.when(DBConnection::getConnection).thenReturn(con);
            when(con.prepareStatement(anyString())).thenReturn(ps);
            when(ps.executeUpdate()).thenReturn(0); // fail case

            ManagerDao dao = new ManagerDao();
            boolean result = dao.provideGoalGuidance(201, "Keep up the pace!");
            assertFalse(result);
        }
    }
}
