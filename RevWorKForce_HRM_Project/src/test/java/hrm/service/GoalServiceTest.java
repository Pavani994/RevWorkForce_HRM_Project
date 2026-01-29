package hrm.service;

import hrm.dao.GoalDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GoalServiceTest {

    private GoalDAO goalDAO;
    private GoalService goalService;

    @BeforeEach
    void setUp() {
        // create mock DAO
        goalDAO = Mockito.mock(GoalDAO.class);

        // create service
        goalService = new GoalService();

        // inject mock DAO using reflection
        try {
            var field = GoalService.class.getDeclaredField("goalDAO");
            field.setAccessible(true);
            field.set(goalService, goalDAO);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADD GOAL =================

    @Test
    void testAddGoal_Success() {

        when(goalDAO.addGoal(anyInt(), anyString(), anyString(), anyString(), anyString()))
                .thenReturn(true);

        boolean result = goalService.addGoal(
                101, "Learn Spring Boot", "2024-12-31", "HIGH", "Complete project"
        );

        assertTrue(result);
        verify(goalDAO).addGoal(anyInt(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testAddGoal_EmptyDescription() {

        boolean result = goalService.addGoal(
                101, "", "2024-12-31", "HIGH", "metrics"
        );

        assertFalse(result);

        verify(goalDAO, never())
                .addGoal(anyInt(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testAddGoal_InvalidWeightage() {

        boolean result = goalService.addGoal(
                101, "Goal desc", "2024-12-31", "URGENT", "metrics"
        );

        assertFalse(result);

        verify(goalDAO, never())
                .addGoal(anyInt(), anyString(), anyString(), anyString(), anyString());
    }

    // ================= VIEW MY GOALS =================

    @Test
    void testViewMyGoals() {

        goalService.viewMyGoals(101);

        verify(goalDAO).viewMyGoals(101);
    }

    // ================= UPDATE GOAL PROGRESS =================

    @Test
    void testUpdateGoalProgress_Success() {

        when(goalDAO.updateGoalProgress(101, 1, 80, "IN_PROGRESS"))
                .thenReturn(true);

        boolean result = goalService.updateGoalProgress(
                101, 1, 80, "IN_PROGRESS"
        );

        assertTrue(result);
        verify(goalDAO).updateGoalProgress(101, 1, 80, "IN_PROGRESS");
    }

    @Test
    void testUpdateGoalProgress_InvalidProgress() {

        boolean result = goalService.updateGoalProgress(
                101, 1, 150, "IN_PROGRESS"
        );

        assertFalse(result);

        verify(goalDAO, never())
                .updateGoalProgress(anyInt(), anyInt(), anyInt(), anyString());
    }

    // ================= VIEW TEAM GOALS =================

    @Test
    void testViewTeamGoals() {

        goalService.viewTeamGoals(201);

        verify(goalDAO).viewTeamGoals(201);
    }

    // ================= PROVIDE GUIDANCE =================

    @Test
    void testProvideGuidance_Success() {

        when(goalDAO.provideGuidance(1, "Good progress"))
                .thenReturn(true);

        boolean result = goalService.provideGuidance(1, "Good progress");

        assertTrue(result);
        verify(goalDAO).provideGuidance(1, "Good progress");
    }

    @Test
    void testProvideGuidance_InvalidGoalId() {

        boolean result = goalService.provideGuidance(0, "Some guidance");

        assertFalse(result);

        verify(goalDAO, never())
                .provideGuidance(anyInt(), anyString());
    }
}
