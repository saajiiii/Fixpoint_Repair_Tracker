
package model;

import java.util.ArrayList;
import java.util.List;

public class RepairJob {

    // The first repair job number will start from 1001.
    private static int jobCounter = 1000;

    private int jobNumber;
    private String customerUsername;
    private String deviceName;
    private List<Service> selectedServices;
    private String status;

    public RepairJob(String customerUsername, String deviceName,
                     List<Service> selectedServices) {

        // Assigns a new number whenever a repair job is created.
        this.jobNumber = ++jobCounter;

        this.customerUsername = customerUsername;
        this.deviceName = deviceName;

        // Creates a separate list to store the selected services.
        // This prevents changes to the original list from directly
        // affecting the repair job's service list.
        this.selectedServices = new ArrayList<>(selectedServices);

        // Every new repair job starts with the Received status.
        this.status = "Received";
    }

    // Returns the repair job details.
    public int getJobNumber() {
        return jobNumber;
    }

    public String getCustomerUsername() {
        return customerUsername;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public List<Service> getSelectedServices() {
        return selectedServices;
    }

    // Gets and updates the current repair status.
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Displays the main repair job information.
    @Override
    public String toString() {
        return String.format(
                "Job #%d | Customer: %s | Device: %s | Status: %s",
                jobNumber, customerUsername, deviceName, status
        );
    }
}
