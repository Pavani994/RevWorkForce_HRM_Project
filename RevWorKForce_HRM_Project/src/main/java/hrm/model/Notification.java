package hrm.model;

public class Notification {

    private int notificationId;
    private int empId;
    private String message;
    private String type;
    private boolean isRead;

    public Notification() {
    }

    public Notification(int notificationId, int empId, String message, String type, boolean isRead) {
        this.notificationId = notificationId;
        this.empId = empId;
        this.message = message;
        this.type = type;
        this.isRead = isRead;
    }

    public int getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(int notificationId) {
        this.notificationId = notificationId;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        isRead = read;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "notificationId=" + notificationId +
                ", empId=" + empId +
                ", type='" + type + '\'' +
                ", isRead=" + isRead +
                '}';
    }
}
