package com.lms.main;

import com.lms.model.Leave;
import com.lms.service.LeaveService;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LeaveService service = new LeaveService();

        while (true) {
            System.out.println("\n--- Leave Management System ---");
            System.out.println("1. Apply Leave");
            System.out.println("2. View Leaves");
            System.out.println("3. Update Leave Status");
            System.out.println("4. Delete Leave");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Leave leave = new Leave();
                    sc.nextLine();

                    System.out.print("Employee Name: ");
                    leave.setEmployeeName(sc.nextLine());

                    System.out.print("Leave Type: ");
                    leave.setLeaveType(sc.nextLine());

                    System.out.print("Start Date (YYYY-MM-DD): ");
                    leave.setStartDate(sc.nextLine());

                    System.out.print("End Date (YYYY-MM-DD): ");
                    leave.setEndDate(sc.nextLine());

                    leave.setStatus("Pending");

                    service.applyLeave(leave);
                    break;

                case 2:
                    List<Leave> leaves = service.viewLeaves();
                    for (Leave l : leaves) {
                        System.out.println(l.getId() + " | " + l.getEmployeeName() + " | " + l.getStatus());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Status: ");
                    String status = sc.nextLine();

                    service.updateLeaveStatus(id, status);
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    service.deleteLeave(delId);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
