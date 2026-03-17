package policy;

import model.Employee;
import model.LeaveRequest;
import exception.InvalidLeaveException;

public class SickLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) throws InvalidLeaveException {
        if (request.getDays() > 2) {
            // Assume we need a medical certificate for > 2 days, just throwing exception
            // for demo
            throw new InvalidLeaveException("Sick leave exceeding 2 days requires a medical certificate.");
        }
        if (employee.getLeaveBalance() < request.getDays()) {
            throw new InvalidLeaveException("Insufficient leave balance for sick leave.");
        }
    }
}
