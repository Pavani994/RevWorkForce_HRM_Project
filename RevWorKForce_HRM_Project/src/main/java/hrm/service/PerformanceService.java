package hrm.service;

import hrm.dao.PerformanceDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PerformanceService {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceService.class);

    private final PerformanceDAO performanceDAO = new PerformanceDAO();

    public boolean submitSelfReview(int empId, String deliverables, String accomplishments,
                                    String improvements, int selfRating, int year) {

        logger.info("Employee {} submitting self-review for year {}", empId, year);

        if (deliverables == null || deliverables.isBlank()) {
            logger.error("Self-review failed for employee {} - Deliverables cannot be empty", empId);
            return false;
        }

        if (accomplishments == null || accomplishments.isBlank()) {
            logger.error("Self-review failed for employee {} - Accomplishments cannot be empty", empId);
            return false;
        }

        if (improvements == null || improvements.isBlank()) {
            logger.error("Self-review failed for employee {} - Improvements cannot be empty", empId);
            return false;
        }

        if (selfRating < 1 || selfRating > 5) {
            logger.error("Invalid self rating {} provided by employee {}", selfRating, empId);
            return false;
        }

        if (year < 2000 || year > 2100) {
            logger.error("Invalid year {} provided by employee {}", year, empId);
            return false;
        }

        boolean status = performanceDAO.submitSelfReview(empId, deliverables, accomplishments, improvements, selfRating, year);

        if (status) {
            logger.info("Self-review submitted successfully for employee {} for year {}", empId, year);
        } else {
            logger.warn("Self-review submission failed at DAO level for employee {}", empId);
        }

        return status;
    }

    public void viewMyReview(int empId, int year) {
        logger.info("Employee {} viewing self-review for year {}", empId, year);
        performanceDAO.viewMyReview(empId, year);
    }

    public boolean managerFeedback(int reviewId, int managerRating, String feedback) {

        logger.info("Manager providing feedback for review {}", reviewId);

        if (reviewId <= 0) {
            logger.error("Invalid review ID {} for manager feedback", reviewId);
            return false;
        }

        if (managerRating < 1 || managerRating > 5) {
            logger.error("Invalid manager rating {} for review {}", managerRating, reviewId);
            return false;
        }

        if (feedback == null || feedback.isBlank()) {
            logger.error("Manager feedback text cannot be empty for review {}", reviewId);
            return false;
        }

        boolean status = performanceDAO.managerFeedback(reviewId, managerRating, feedback);

        if (status) {
            logger.info("Manager feedback submitted successfully for review {}", reviewId);
        } else {
            logger.warn("Manager feedback submission failed for review {}", reviewId);
        }

        return status;
    }

    public void viewTeamPerformanceReviews(int managerId) {
        logger.info("Manager {} viewing team performance reviews", managerId);
        performanceDAO.viewTeamPerformanceReviews(managerId);
    }

    public void listSelfReviews(int empId) {
        logger.info("Listing all self-reviews for employee {}", empId);
        performanceDAO.listSelfReviews(empId);
    }

    public void listManagerFeedbackGiven(int empId) {
        logger.info("Listing manager feedback given by employee {}", empId);
        performanceDAO.listManagerFeedbackGiven(empId);
    }

    public void viewManagerFeedbackByReviewId(int reviewId) {

        if (reviewId <= 0) {
            logger.error("Invalid review ID {} while fetching manager feedback", reviewId);
            return;
        }

        logger.info("Fetching manager feedback for review {}", reviewId);
        performanceDAO.viewManagerFeedbackByReviewId(reviewId);
    }
}
