
package data;

import model.Customer;
import model.RepairJob;
import model.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {

    // Fixed inspection fee charged for checking a device.
    public static final double INSPECTION_FEE = 700.0;

    // Stores all available repair services.
    public static List<Service> services = new ArrayList<>();

    // Stores customer details using their usernames.
    public static Map<String, Customer> customers = new HashMap<>();

    // Keeps a record of all repair jobs.
    public static List<RepairJob> allJobs = new ArrayList<>();

    // Adds some default services and sample customers
    // when the program starts.
    static {

        // Available repair services.
        services.add(new Service("S01", "Screen Replacement", 15000.0, 2));
        services.add(new Service("S02", "Battery Replacement", 6500.0, 1));
        services.add(new Service("S03", "Charging Port Repair", 4500.0, 1));
        services.add(new Service("S04", "Software Reinstallation", 2500.0, 1));
        services.add(new Service("S05", "Camera Lens Replacement", 5500.0, 2));
        services.add(new Service("S06", "Speaker / Mic Repair", 3500.0, 1));
        services.add(new Service("S07", "Water Damage Diagnostics", 4000.0, 3));
        services.add(new Service("S08", "Back Glass Replacement", 8000.0, 2));

        // Sample customer accounts for testing.
        customers.put("john", new Customer("john", "pass123", "John Perera"));
        customers.put("amaya", new Customer("amaya", "pass123", "Amaya Silva"));
        customers.put("kasun", new Customer("kasun", "pass123", "Kasun Fernando"));
    }
}
