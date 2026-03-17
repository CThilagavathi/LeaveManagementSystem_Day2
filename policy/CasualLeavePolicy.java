package policy;

import model.Employee;
import model.LeaveRequest;
import exception.InvalidLeaveException;

public class CasualLeavePolicy implements LeavePolicy {
    @Override
    public void validateLeave(Employee employee, LeaveRequest request) throws InvalidLeaveException {
        if (request.getDays() > 3) {
            throw new InvalidLeaveException("Casual leave cannot exceed 3 consecutive days.");
        }
        if (employee.getLeaveBalance() < request.getDays()) {
            throw new InvalidLeaveException("Insufficient leave balance (Requst days: " + request.getDays()
                    + ", Balance: " + employee.getLeaveBalance() + ").");
        }
    }
}
