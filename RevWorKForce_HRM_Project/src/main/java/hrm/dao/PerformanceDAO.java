package hrm.dao;

import hrm.config.DBConnection;
import hrm.config.LogConfig;
import org.slf4j.Logger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PerformanceDAO {

    private static final Logger logger = LogConfig.getLogger(PerformanceDAO.class);

    public boolean submitSelfReview(int empId, String deliverables, String accomplishments,
                                    String improvements, int selfRating, int year) {

        String sql = """
                INSERT INTO performance_review(emp_id, deliverables, accomplishments, improvements,
                                               self_rating, review_year)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, deliverables);
            ps.setString(3, accomplishments);
            ps.setString(4, improvements);
            ps.setInt(5, selfRating);
            ps.setInt(6, year);

            boolean success = ps.executeUpdate() > 0;
            logger.info("Self review submitted by empId {} for year {} - {}", empId, year,
                    success ? "SUCCESS" : "FAILED");
            return success;

        } catch (Exception e) {
            logger.error("Error submitting self review for empId {}", empId, e);
        }

        return false;
    }

    public void viewMyReview(int empId, int year) {

        String sql = """
                SELECT review_id, deliverables, accomplishments, improvements,
                       self_rating, manager_rating, manager_feedback, review_year
                FROM performance_review
                WHERE emp_id=? AND review_year=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setInt(2, year);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Performance Review -> EmpId: {}, Year: {}, SelfRating: {}",
                        empId, year, rs.getInt("self_rating"));

                logger.debug("Deliverables: {}, Accomplishments: {}, Improvements: {}",
                        rs.getString("deliverables"),
                        rs.getString("accomplishments"),
                        rs.getString("improvements"));

                logger.info("Manager Rating: {}, Manager Feedback: {}",
                        rs.getObject("manager_rating"),
                        rs.getString("manager_feedback"));

            } else {
                logger.warn("No performance review found for empId {} in year {}", empId, year);
            }

        } catch (Exception e) {
            logger.error("Error viewing performance review for empId {}", empId, e);
        }
    }

    public boolean managerFeedback(int reviewId, int managerRating, String feedback) {

        String sql = """
                UPDATE performance_review
                SET manager_rating=?, manager_feedback=?
                WHERE review_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerRating);
            ps.setString(2, feedback);
            ps.setInt(3, reviewId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                int empId = getEmpIdByReviewId(reviewId, con);

                if (empId != -1) {
                    NotificationDAO notificationDAO = new NotificationDAO();
                    notificationDAO.addNotification(
                            empId,
                            "Manager submitted feedback for your Performance Review (ReviewID: " + reviewId + ")",
                            "PERFORMANCE"
                    );
                }

                logger.info("Manager feedback submitted for reviewId {}", reviewId);
                return true;
            }

        } catch (Exception e) {
            logger.error("Error submitting manager feedback for reviewId {}", reviewId, e);
        }

        return false;
    }

    public void viewTeamPerformanceReviews(int managerId) {

        String sql = """
                SELECT pr.review_id, pr.emp_id, pr.review_year,
                       pr.self_rating, pr.manager_rating
                FROM performance_review pr
                JOIN employee e ON pr.emp_id = e.emp_id
                WHERE e.manager_id = ?
                ORDER BY pr.review_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, managerId);
            ResultSet rs = ps.executeQuery();

            logger.info("Fetching team performance reviews for managerId {}", managerId);

            boolean found = false;
            while (rs.next()) {
                found = true;
                logger.info("ReviewID: {}, EmpID: {}, Year: {}, SelfRating: {}, ManagerRating: {}",
                        rs.getInt("review_id"),
                        rs.getInt("emp_id"),
                        rs.getInt("review_year"),
                        rs.getInt("self_rating"),
                        rs.getObject("manager_rating"));
            }

            if (!found) {
                logger.info("No performance reviews found for team of managerId {}", managerId);
            }

        } catch (Exception e) {
            logger.error("Error fetching team performance reviews for managerId {}", managerId, e);
        }
    }

    public void listSelfReviews(int empId) {

        String sql = """
                SELECT review_id, review_year, self_rating, manager_rating
                FROM performance_review
                WHERE emp_id=?
                ORDER BY review_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            logger.info("Listing self reviews for empId {}", empId);

            while (rs.next()) {
                logger.info("ReviewID: {}, Year: {}, SelfRating: {}, ManagerRating: {}",
                        rs.getInt("review_id"),
                        rs.getInt("review_year"),
                        rs.getInt("self_rating"),
                        rs.getObject("manager_rating"));
            }

        } catch (Exception e) {
            logger.error("Error listing self reviews for empId {}", empId, e);
        }
    }

    public void listManagerFeedbackGiven(int empId) {

        String sql = """
                SELECT review_id, review_year, manager_rating
                FROM performance_review
                WHERE emp_id=? AND manager_rating IS NOT NULL
                ORDER BY review_id DESC
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            logger.info("Listing manager feedback for empId {}", empId);

            while (rs.next()) {
                logger.info("ReviewID: {}, Year: {}, ManagerRating: {}",
                        rs.getInt("review_id"),
                        rs.getInt("review_year"),
                        rs.getInt("manager_rating"));
            }

        } catch (Exception e) {
            logger.error("Error listing manager feedback for empId {}", empId, e);
        }
    }

    public void viewManagerFeedbackByReviewId(int reviewId) {

        String sql = """
                SELECT manager_rating, manager_feedback
                FROM performance_review
                WHERE review_id=?
                """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                logger.info("Manager Feedback for reviewId {} -> Rating: {}, Feedback: {}",
                        reviewId,
                        rs.getObject("manager_rating"),
                        rs.getString("manager_feedback"));
            } else {
                logger.warn("Invalid reviewId {} for manager feedback view", reviewId);
            }

        } catch (Exception e) {
            logger.error("Error viewing manager feedback for reviewId {}", reviewId, e);
        }
    }

    private int getEmpIdByReviewId(int reviewId, Connection con) {

        String sql = "SELECT emp_id FROM performance_review WHERE review_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("emp_id");
        } catch (Exception e) {
            logger.error("Error fetching empId for reviewId {}", reviewId, e);
        }

        return -1;
    }
}
