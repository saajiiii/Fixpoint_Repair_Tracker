
package model;

public class Service {

    private String serviceId;
    private String name;
    private double charge;
    private int estimatedDays;

    // Stores the details of a repair service.
    public Service(String serviceId, String name, double charge, int estimatedDays) {
        this.serviceId = serviceId;
        this.name = name;
        this.charge = charge;
        this.estimatedDays = estimatedDays;
    }

    // Returns the service ID.
    public String getServiceId() {
        return serviceId;
    }

    // Gets and updates the service name.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Gets and updates the repair charge.
    public double getCharge() {
        return charge;
    }

    public void setCharge(double charge) {
        this.charge = charge;
    }

    // Gets and updates the estimated repair time.
    public int getEstimatedDays() {
        return estimatedDays;
    }

    public void setEstimatedDays(int estimatedDays) {
        this.estimatedDays = estimatedDays;
    }

    // Displays the service details in a readable format.
    @Override
    public String toString() {
        return String.format("[%s] %s - LKR %.2f (%d days)",
                serviceId, name, charge, estimatedDays);
    }
}
