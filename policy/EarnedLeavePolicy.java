package policy;

import model.Employee;
import model.ContractEmployee;
import model.LeaveRequest;
import exception.InvalidLeaveException;

public class EarnedLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) throws InvalidLeaveException {
        if (request.getDays() < 1) {
            throw new InvalidLeaveException("Earned leave must be requested for at least 1 day.");
        }
        if (employee.getLeaveBalance() < request.getDays()) {
            throw new InvalidLeaveException("Insufficient leave balance for earned leave.");
        }
        // Additional business rule: Contract employees cannot take earned leave
        if (employee instanceof ContractEmployee) {
            throw new InvalidLeaveException("Contract employees are not eligible for Earned Leave.");
        }
    }
}
