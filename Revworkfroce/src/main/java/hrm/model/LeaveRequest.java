package hrm.model;

public class LeaveRequest {

    private int leaveId;
    private int empId;
    private String fromDate;
    private String toDate;
    private String leaveType;
    private String reason;
    private String status;
    private String managerComment;
    private String appliedDate;

    public LeaveRequest() {
    }

    public LeaveRequest(int leaveId, int empId, String fromDate, String toDate,
                        String leaveType, String reason, String status,
                        String managerComment, String appliedDate) {
        this.leaveId = leaveId;
        this.empId = empId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.leaveType = leaveType;
        this.reason = reason;
        this.status = status;
        this.managerComment = managerComment;
        this.appliedDate = appliedDate;
    }

    public int getLeaveId() {
        return leaveId;
    }

    public void setLeaveId(int leaveId) {
        this.leaveId = leaveId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getManagerComment() {
        return managerComment;
    }

    public void setManagerComment(String managerComment) {
        this.managerComment = managerComment;
    }

    public String getAppliedDate() {
        return appliedDate;
    }

    public void setAppliedDate(String appliedDate) {
        this.appliedDate = appliedDate;
    }

    @Override
    public String toString() {
        return "LeaveRequest{" +
                "leaveId=" + leaveId +
                ", empId=" + empId +
                ", fromDate='" + fromDate + '\'' +
                ", toDate='" + toDate + '\'' +
                ", leaveType='" + leaveType + '\'' +
                ", status='" + status + '\'' +
                ", appliedDate='" + appliedDate + '\'' +
                '}';
    }
}
