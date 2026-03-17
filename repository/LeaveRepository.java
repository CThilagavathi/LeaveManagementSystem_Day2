package repository;

import java.util.ArrayList;
import java.util.List;
import model.LeaveRequest;

public class LeaveRepository {
    // AGGREGATION: LeaveRepository "has-a" list of LeaveRequests.
    // The LeaveRequests can exist independently outside the Repository.
    private List<LeaveRequest> requests;

    public LeaveRepository() {
        this.requests = new ArrayList<>();
    }

    public void addRequest(LeaveRequest request) {
        requests.add(request);
    }

    public List<LeaveRequest> getRequests() {
        return requests;
    }

    public void displayAllRequests() {
        System.out.println("\n--- All Leave Requests (Repository Data) ---");
        for (LeaveRequest req : requests) {
            System.out.println("ID: " + req.getRequestId() +
                    " | Employee: " + req.getEmployee().getName() +
                    " | Type: " + req.getLeaveType() +
                    " | Days: " + req.getDays() +
                    " | Status: " + req.getStatus());
        }
        System.out.println("--------------------------------------------");
    }
}
