package hrm.dao;

import hrm.config.DBConnection;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.sql.Connection;
import java.sql.PreparedStatement;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AdminDaoTest {

    @Test
    void testAddEmployee_Success() throws Exception {

        // create mocks
        Connection connection = mock(Connection.class);
        PreparedStatement preparedStatement = mock(PreparedStatement.class);

        // mock static DButil.getConnection()
        try (MockedStatic<DBConnection> mockedDB = mockStatic(DBConnection.class)) {

            mockedDB.when(DBConnection::getConnection)
                    .thenReturn(connection);

            when(connection.prepareStatement(anyString()))
                    .thenReturn(preparedStatement);

            when(preparedStatement.executeUpdate())
                    .thenReturn(1); // success

            AdminDao adminDAO = new AdminDao();

            boolean result = adminDAO.addEmployee(
                    101, 9876543210L, "Chennai", 9999999999L,
                    "1999-01-01", "IT", "Developer",
                    "2024-01-01", 0, "ADMIN"
            );

            assertTrue(result);

            verify(preparedStatement).executeUpdate();
        }
    }
}
