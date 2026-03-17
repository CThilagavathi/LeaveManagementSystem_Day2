package policy;

import model.Employee;
import model.LeaveRequest;
import exception.InvalidLeaveException;

public interface LeavePolicy {
    /**
     * Validates if the leave request satisfies the policy rules.
     * Throws an exception if the policy is violated.
     */
    void validateLeave(Employee employee, LeaveRequest request) throws InvalidLeaveException;
}
