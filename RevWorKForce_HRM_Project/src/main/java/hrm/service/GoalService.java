package hrm.service;

import hrm.dao.GoalDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GoalService {

    private static final Logger logger = LoggerFactory.getLogger(GoalService.class);

    private final GoalDAO goalDAO = new GoalDAO();

    public boolean addGoal(int empId, String desc, String deadline, String weightage, String metrics) {

        logger.info("Employee {} is attempting to add a new goal", empId);

        if (desc == null || desc.isBlank()) {
            logger.error("Goal creation failed for employee {} - Description cannot be empty", empId);
            return false;
        }

        if (deadline == null || deadline.isBlank()) {
            logger.error("Goal creation failed for employee {} - Deadline cannot be empty", empId);
            return false;
        }

        if (weightage == null || weightage.isBlank()) {
            weightage = "MEDIUM";
            logger.info("Weightage not provided. Defaulting to MEDIUM for employee {}", empId);
        }

        weightage = weightage.toUpperCase();
        if (!(weightage.equals("HIGH") || weightage.equals("MEDIUM") || weightage.equals("LOW"))) {
            logger.error("Invalid weightage '{}' provided by employee {}", weightage, empId);
            return false;
        }

        if (metrics == null) metrics = "";

        boolean status = goalDAO.addGoal(empId, desc, deadline, weightage, metrics);

        if (status) {
            logger.info("Goal added successfully for employee {}", empId);
        } else {
            logger.warn("Goal creation failed at DAO level for employee {}", empId);
        }

        return status;
    }

    public void viewMyGoals(int empId) {
        logger.info("Fetching goals for employee {}", empId);
        goalDAO.viewMyGoals(empId);
    }

    public boolean updateGoalProgress(int empId, int goalId, int progress, String status) {

        logger.info("Employee {} updating progress for goal {}", empId, goalId);

        if (goalId <= 0) {
            logger.error("Invalid goal ID {} provided by employee {}", goalId, empId);
            return false;
        }

        if (progress < 0 || progress > 100) {
            logger.error("Invalid progress {} for goal {} by employee {}", progress, goalId, empId);
            return false;
        }

        if (status == null || status.isBlank()) {
            status = "IN_PROGRESS";
            logger.info("Status not provided. Defaulting to IN_PROGRESS for goal {}", goalId);
        }

        status = status.toUpperCase();

        if (!(status.equals("NOT_STARTED") || status.equals("IN_PROGRESS") || status.equals("COMPLETED"))) {
            logger.error("Invalid status '{}' for goal {} by employee {}", status, goalId, empId);
            return false;
        }

        // auto completed if progress is 100
        if (progress == 100) {
            status = "COMPLETED";
            logger.info("Goal {} marked as COMPLETED because progress is 100%", goalId);
        }

        boolean updateStatus = goalDAO.updateGoalProgress(empId, goalId, progress, status);

        if (updateStatus) {
            logger.info("Goal {} updated successfully for employee {}", goalId, empId);
        } else {
            logger.warn("Failed to update goal {} for employee {}", goalId, empId);
        }

        return updateStatus;
    }

    public void viewTeamGoals(int managerId) {
        logger.info("Manager {} viewing team goals", managerId);
        goalDAO.viewTeamGoals(managerId);
    }

    public boolean provideGuidance(int goalId, String guidance) {

        logger.info("Providing guidance for goal {}", goalId);

        if (goalId <= 0) {
            logger.error("Invalid goal ID {} while providing guidance", goalId);
            return false;
        }

        if (guidance == null || guidance.isBlank()) {
            logger.error("Guidance text cannot be empty for goal {}", goalId);
            return false;
        }

        boolean status = goalDAO.provideGuidance(goalId, guidance);

        if (status) {
            logger.info("Guidance added successfully for goal {}", goalId);
        } else {
            logger.warn("Failed to add guidance for goal {}", goalId);
        }

        return status;
    }
}
