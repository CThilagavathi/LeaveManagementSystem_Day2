package service;

import model.Employee;
import model.LeaveRequest;
import model.LeaveStatus;
import policy.LeavePolicy;
import policy.CasualLeavePolicy;
import policy.SickLeavePolicy;
import policy.EarnedLeavePolicy;
import exception.InvalidLeaveException;

public class LeaveService {
    // COMPOSITION: LeaveService "owns" its LeavePolicies.
    // If the LeaveService stops existing, these specific policy instances also
    // cease to exist.
    private LeavePolicy casualLeavePolicy;
    private LeavePolicy sickLeavePolicy;
    private LeavePolicy earnedLeavePolicy;

    public LeaveService() {
        // Instantiating parts inside the whole implies Composition
        this.casualLeavePolicy = new CasualLeavePolicy();
        this.sickLeavePolicy = new SickLeavePolicy();
        this.earnedLeavePolicy = new EarnedLeavePolicy();
    }

    public void processLeaveRequest(LeaveRequest request) {
        Employee employee = request.getEmployee();
        LeavePolicy policy = getPolicy(request.getLeaveType());

        if (policy == null) {
            request.setStatus(LeaveStatus.REJECTED);
            System.out.println("Result: REJECTED - Invalid leave type for request " + request.getRequestId());
            return;
        }

        try {
            // 1. Validate & 2. Apply policy
            policy.validateLeave(employee, request);

            // 3. Deduct balance
            employee.setLeaveBalance(employee.getLeaveBalance() - request.getDays());

            // 4. Change status
            request.setStatus(LeaveStatus.APPROVED);
            System.out.println(
                    "Result: APPROVED - Request " + request.getRequestId() + " for " + request.getDays() + " days.");

        } catch (InvalidLeaveException e) {
            request.setStatus(LeaveStatus.REJECTED);
            System.out.println("Result: REJECTED - " + e.getMessage());
        }
    }

    private LeavePolicy getPolicy(String leaveType) {
        if (leaveType == null)
            return null;
        switch (leaveType.toUpperCase()) {
            case "CASUAL":
                return casualLeavePolicy;
            case "SICK":
                return sickLeavePolicy;
            case "EARNED":
                return earnedLeavePolicy;
            default:
                return null;
        }
    }
}
