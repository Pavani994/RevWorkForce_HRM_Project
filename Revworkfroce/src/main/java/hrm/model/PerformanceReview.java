package hrm.model;

public class PerformanceReview {

    private int reviewId;
    private int empId;
    private String deliverables;
    private String accomplishments;
    private String improvements;
    private int selfRating;
    private int managerRating;
    private String managerFeedback;
    private int reviewYear;

    public PerformanceReview() {
    }

    public PerformanceReview(int reviewId, int empId, String deliverables, String accomplishments,
                             String improvements, int selfRating, int managerRating,
                             String managerFeedback, int reviewYear) {
        this.reviewId = reviewId;
        this.empId = empId;
        this.deliverables = deliverables;
        this.accomplishments = accomplishments;
        this.improvements = improvements;
        this.selfRating = selfRating;
        this.managerRating = managerRating;
        this.managerFeedback = managerFeedback;
        this.reviewYear = reviewYear;
    }

    public int getReviewId() {
        return reviewId;
    }

    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getDeliverables() {
        return deliverables;
    }

    public void setDeliverables(String deliverables) {
        this.deliverables = deliverables;
    }

    public String getAccomplishments() {
        return accomplishments;
    }

    public void setAccomplishments(String accomplishments) {
        this.accomplishments = accomplishments;
    }

    public String getImprovements() {
        return improvements;
    }

    public void setImprovements(String improvements) {
        this.improvements = improvements;
    }

    public int getSelfRating() {
        return selfRating;
    }

    public void setSelfRating(int selfRating) {
        this.selfRating = selfRating;
    }

    public int getManagerRating() {
        return managerRating;
    }

    public void setManagerRating(int managerRating) {
        this.managerRating = managerRating;
    }

    public String getManagerFeedback() {
        return managerFeedback;
    }

    public void setManagerFeedback(String managerFeedback) {
        this.managerFeedback = managerFeedback;
    }

    public int getReviewYear() {
        return reviewYear;
    }

    public void setReviewYear(int reviewYear) {
        this.reviewYear = reviewYear;
    }

    @Override
    public String toString() {
        return "PerformanceReview{" +
                "reviewId=" + reviewId +
                ", empId=" + empId +
                ", selfRating=" + selfRating +
                ", managerRating=" + managerRating +
                ", reviewYear=" + reviewYear +
                '}';
    }
}
