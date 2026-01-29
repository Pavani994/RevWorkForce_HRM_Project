package hrm.model;

public class LeaveBalance {

    private int empId;
    private int cl;
    private int sl;
    private int pl;

    public LeaveBalance() {
    }

    public LeaveBalance(int empId, int cl, int sl, int pl) {
        this.empId = empId;
        this.cl = cl;
        this.sl = sl;
        this.pl = pl;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public int getCl() {
        return cl;
    }

    public void setCl(int cl) {
        this.cl = cl;
    }

    public int getSl() {
        return sl;
    }

    public void setSl(int sl) {
        this.sl = sl;
    }

    public int getPl() {
        return pl;
    }

    public void setPl(int pl) {
        this.pl = pl;
    }

    @Override
    public String toString() {
        return "LeaveBalance{" +
                "empId=" + empId +
                ", Casual Leave=" + cl +
                ", Sick Leave=" + sl +
                ", Paid Leave=" + pl +
                '}';
    }
}
