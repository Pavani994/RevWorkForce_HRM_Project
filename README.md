# RevWorkForce – Human Resource Management System
RevWorkForce is a console-based Human Resource Management (HRM) application developed using Java and JDBC.
The application manages Employees, Managers, and Admins with role-based access control and supports core HR operations such as employee management, leave management, performance reviews, and notifications.

The project follows a layered architecture and uses Log4j 2 for logging and MySQL as the backend database.

## Project Architecture

The application follows a **layered architecture** to ensure separation of concerns
and maintainability.

### 1. Main Layer
- Entry point of the application (`Main.java`)
- Handles console-based user interaction
- Controls application flow based on user roles  
  (**Admin / Manager / Employee**)

### 2. Controller Layer
- Handles user input
- Delegates requests to services
- Role-based controllers:
  - LoginController
  - AdminController
  - ManagerController
  - EmployeeController
  - LeaveController
  - NotificationController
  - PerformanceController

### 3. Service Layer
- Contains business logic
- Acts as a bridge between Controller and DAO layers
- Services include:
  - AuthService
  - EmployeeService
  - AdminService
  - LeaveService
  - PerformanceService
  - NotificationService

### 4. DAO Layer
- Handles all database operations using **JDBC**
- Uses `PreparedStatement`
- DAOs include:
  - EmployeeDAO
  - LeaveApplicationDAO
  - LeaveBalanceDAO
  - PerformanceReviewDAO
  - GoalDAO
  - NotificationDAO

### 5. Model Layer
- Contains POJOs (Plain Old Java Objects)
- Core entities:
  - Employee
  - LeaveApplication
  - LeaveBalance
  - PerformanceReview
  - Goal
  - Notification

### 6. Utility / Config Layer
- Database connection handling
- Password hashing
- Date utilities
- Log4j2 configuration

---

## Database Design

- Database Name: **rev_workforce**
- Fully normalized (3NF)
- Enforced using **foreign keys**
- Key tables:
  - departments
  - designations
  - employees
  - leave_types
  - leave_balances
  - leave_applications
  - performance_reviews
  - goals
  - notifications
  - holidays

🔹 `employees.manager_id` is a **self-referencing foreign key**
to represent manager–employee hierarchy.

---

## Authentication & Roles

### Employee
- View & update profile
- Apply / cancel leave
- View leave status & balance
- View manager feedback
- Set and update goals
- Receive notifications

### Manager
- View team members
- Approve / reject leave requests
- View team leave balances
- Review performance
- Provide feedback & ratings

### Admin
- Add / update employees
- Activate / deactivate employees
- Assign managers
- Configure departments & designations
- Configure leave types & quotas
- Adjust leave balances
- View reports & audit logs

---

## Logging

- Implemented using **Log4j 2**
- Logs:
  - Login attempts
  - Leave requests & approvals
  - Errors & exceptions
- Output:
  - Console
  - Log files

---

## Testing

- Unit testing using **JUnit 5**
- Mock testing using **Mockito**
- Business logic tested independently from database

---

## Technology Stack

- Java
- JDBC
- MySQL
- Maven
- Log4j 2
- JUnit 5
- Mockito

---

## Repository Contents

- Java source code
- DAO, Service, Controller layers
- ERD diagram
- SQL scripts
- Project documentation

---

##  How to Run

1. Create MySQL database `rev_workforce`
2. Execute SQL scripts
3. Update DB credentials in `DBConnection`
4. Run `Main.java`
