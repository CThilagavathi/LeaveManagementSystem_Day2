package model;

/**
 * Represents a leave request made by an employee.
 */
public class LeaveRequest {
    private String requestId;

    // ASSOCIATION: LeaveRequest "has-a" relationship with Employee (LeaveRequest ->
    // Employee)
    // The LeaveRequest knows which Employee it belongs to, but their lifecycles are
    // independent.
    private Employee employee;

    private int days;
    private LeaveStatus status;
    private String leaveType;

    public LeaveRequest(String requestId, Employee employee, int days, String leaveType) {
        this.requestId = requestId;
        this.employee = employee;
        this.days = days;
        this.leaveType = leaveType;
        this.status = LeaveStatus.PENDING; // Initial status is PENDING
    }

    public String getRequestId() {
        return requestId;
    }

    public Employee getEmployee() {
        return employee;
    }

    public int getDays() {
        return days;
    }

    public LeaveStatus getStatus() {
        return status;
    }

    public void setStatus(LeaveStatus status) {
        this.status = status;
    }

    public String getLeaveType() {
        return leaveType;
    }
}
