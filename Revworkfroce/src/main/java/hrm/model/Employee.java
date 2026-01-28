package hrm.model;

public class Employee {
    private int empId;
    private long phone;
    private String address;
    private long emergencyContact;
    private String dob;
    private String department;
    private String designation;
    private String joiningDate;
    private Integer managerId;
    private String role;
    private boolean status;

    public Employee() {}

    public Employee(int empId, long phone, String address, long emergencyContact,
                    String dob, String department, String designation,
                    String joiningDate, Integer managerId, String role, boolean status) {
        this.empId = empId;
        this.phone = phone;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.dob = dob;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;
        this.managerId = managerId;
        this.role = role;
        this.status = status;
    }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public long getPhone() { return phone; }
    public void setPhone(long phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public long getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(long emergencyContact) { this.emergencyContact = emergencyContact; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getJoiningDate() { return joiningDate; }
    public void setJoiningDate(String joiningDate) { this.joiningDate = joiningDate; }

    public Integer getManagerId() { return managerId; }
    public void setManagerId(Integer managerId) { this.managerId = managerId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
}
