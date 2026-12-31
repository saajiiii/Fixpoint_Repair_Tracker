
package model;

import java.util.ArrayList;
import java.util.List;

public class Booking {

    private String customerUsername;
    private List<RepairJob> jobs;
    private double totalBill;

    // Creates a booking for a particular customer.
    public Booking(String customerUsername) {
        this.customerUsername = customerUsername;

        // Starts with an empty list because no repair jobs
        // have been added to the booking yet.
        this.jobs = new ArrayList<>();
    }

    // Adds a repair job to the customer's booking.
    public void addJob(RepairJob job) {
        jobs.add(job);
    }

    // Returns all repair jobs in the booking.
    public List<RepairJob> getJobs() {
        return jobs;
    }

    // Returns the customer's username.
    public String getCustomerUsername() {
        return customerUsername;
    }

    // Gets and updates the total booking bill.
    public double getTotalBill() {
        return totalBill;
    }

    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }
}
