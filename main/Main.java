package main;

import model.Employee;
import model.PermanentEmployee;
import model.ContractEmployee;
import model.LeaveRequest;
import service.LeaveService;
import repository.LeaveRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
        public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);
                LeaveRepository repository = new LeaveRepository();
                LeaveService service = new LeaveService();

                List<Employee> employees = new ArrayList<>();
                employees.add(new PermanentEmployee("E01", "Alice [Permanent]", 15));
                employees.add(new ContractEmployee("C01", "Bob [Contract]", 5));

                int requestIdCounter = 101;

                System.out.println("==========================================");
                System.out.println("   INTERACTIVE LEAVE MANAGEMENT SYSTEM    ");
                System.out.println("==========================================");

                while (true) {
                        System.out.println("\n--- MAIN MENU ---");
                        System.out.println("1. View Employees & Leave Balances");
                        System.out.println("2. Apply for Leave");
                        System.out.println("3. View All Leave Requests");
                        System.out.println("4. Exit");
                        System.out.print("Enter your choice: ");

                        String choice = scanner.nextLine().trim();

                        switch (choice) {
                                case "1":
                                        System.out.println("\n--- Employees ---");
                                        for (int i = 0; i < employees.size(); i++) {
                                                Employee emp = employees.get(i);
                                                System.out.printf("%d. %s (ID: %s) - Balance: %d (Max: %d)%n",
                                                                i + 1, emp.getName(), emp.getEmployeeId(),
                                                                emp.getLeaveBalance(), emp.calculateMaxAllowedLeave());
                                        }
                                        break;
                                case "2":
                                        System.out.println("\n--- Apply for Leave ---");
                                        System.out.println("Select Employee:");
                                        for (int i = 0; i < employees.size(); i++) {
                                                System.out.println((i + 1) + ". " + employees.get(i).getName());
                                        }
                                        System.out.print("Enter employee number: ");

                                        int empIndex;
                                        try {
                                                empIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
                                                if (empIndex < 0 || empIndex >= employees.size()) {
                                                        System.out.println("Error: Invalid employee selection.");
                                                        continue;
                                                }
                                        } catch (NumberFormatException e) {
                                                System.out.println("Error: Valid number required.");
                                                continue;
                                        }

                                        Employee selectedEmp = employees.get(empIndex);

                                        System.out.print("Enter Leave Type (CASUAL/SICK/EARNED): ");
                                        String leaveType = scanner.nextLine().trim().toUpperCase();

                                        System.out.print("Enter number of days: ");
                                        int days;
                                        try {
                                                days = Integer.parseInt(scanner.nextLine().trim());
                                                if (days <= 0) {
                                                        System.out.println("Error: Days must be greater than 0.");
                                                        continue;
                                                }
                                        } catch (NumberFormatException e) {
                                                System.out.println("Error: Valid number required.");
                                                continue;
                                        }

                                        String reqId = "REQ-" + (requestIdCounter++);
                                        LeaveRequest request = new LeaveRequest(reqId, selectedEmp, days, leaveType);

                                        System.out.println("\nProcessing Request...");
                                        service.processLeaveRequest(request);
                                        // Add the request to repository regardless of result for tracking
                                        repository.addRequest(request);
                                        break;
                                case "3":
                                        repository.displayAllRequests();
                                        break;
                                case "4":
                                        System.out.println("Exiting the system. Goodbye!");
                                        scanner.close();
                                        return;
                                default:
                                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                        }
                }
        }
}
