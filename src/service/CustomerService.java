package service;

import data.DataStore;
import model.Booking;
import model.Customer;
import model.RepairJob;
import model.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CustomerService {

    // Checks the customer's login details.
    public Customer login(Scanner scanner) {
        System.out.print("Enter Customer Username: ");
        String user = scanner.nextLine().trim();

        System.out.print("Enter Password: ");
        String pass = scanner.nextLine().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            System.out.println("Error: Username and password cannot be empty.");
            return null;
        }

        Customer customer = DataStore.customers.get(user);

        if (customer != null && customer.getPassword().equals(pass)) {
            System.out.println("Welcome, " + customer.getFullName() + "!");
            return customer;
        }

        System.out.println("Error: Invalid customer username or password.");
        return null;
    }

    // Displays the customer menu.
    public void showCustomerMenu(Scanner scanner, Customer customer) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n CUSTOMER MENU (" + customer.getFullName() + ") ");
            System.out.println("1. View Available Repair Services");
            System.out.println("2. Book a Repair Job");
            System.out.println("3. Check Repair Job Status");
            System.out.println("0. Logout");
            System.out.print("Select option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    listServices();
                    break;

                case "2":
                    bookRepair(scanner, customer);
                    break;

                case "3":
                    checkJobStatus(scanner, customer);
                    break;

                case "0":
                    loggedIn = false;
                    System.out.println("Logged out of Customer portal.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Displays all available repair services.
    public void listServices() {
        System.out.println("\n AVAILABLE REPAIR SERVICES ");

        if (DataStore.services.isEmpty()) {
            System.out.println("No repair services currently available.");
            return;
        }

        for (Service service : DataStore.services) {
            System.out.println(service);
        }
    }

    // Allows a customer to book repairs for one or more devices.
    private void bookRepair(Scanner scanner, Customer customer) {
        Booking booking = new Booking(customer.getUsername());
        boolean addingDevices = true;

        while (addingDevices) {
            System.out.print("\nEnter Device Name/Model (e.g., iPhone 13): ");
            String deviceName = scanner.nextLine().trim();

            if (deviceName.isEmpty()) {
                System.out.println("Device name cannot be empty.");
                continue;
            }

            List<Service> chosenServices = new ArrayList<>();
            boolean modifyingServices = true;

            // The customer can change their selected services
            // until they confirm the selection with DONE.
            while (modifyingServices) {
                listServices();

                System.out.println("\nSelected services for " + deviceName + ":");

                if (chosenServices.isEmpty()) {
                    System.out.println("  (None yet)");
                } else {
                    for (Service service : chosenServices) {
                        System.out.println("  - " + service);
                    }
                }

                System.out.println("Commands: [ADD <ID>] to add | [REM <ID>] to remove | [DONE] to confirm device");
                System.out.print("Enter command: ");

                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("DONE")) {
                    if (chosenServices.isEmpty()) {
                        System.out.println("Please select at least one repair service before confirming.");
                    } else {
                        modifyingServices = false;
                    }

                } else if (input.toUpperCase().startsWith("ADD ")) {
                    String id = input.substring(4).trim();
                    Service found = findServiceById(id);

                    if (found != null) {
                        chosenServices.add(found);
                        System.out.println("Added: " + found.getName());
                    } else {
                        System.out.println("Service ID '" + id + "' not found.");
                    }

                } else if (input.toUpperCase().startsWith("REM ")) {
                    String id = input.substring(4).trim();

                    // Removes selected services that match the entered ID.
                    boolean removed = chosenServices.removeIf(
                            service -> service.getServiceId().equalsIgnoreCase(id)
                    );

                    if (removed) {
                        System.out.println("Removed service ID: " + id.toUpperCase());
                    } else {
                        System.out.println("Service ID '" + id + "' was not in your selected list.");
                    }

                } else {
                    System.out.println("Invalid command. Example: ADD S01, REM S01, or DONE.");
                }
            }

            // Creates a repair job for the current device.
            RepairJob job = new RepairJob(
                    customer.getUsername(),
                    deviceName,
                    chosenServices
            );

            booking.addJob(job);

            System.out.print("Add another device to this booking? (yes/no): ");

            if (!scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                addingDevices = false;
            }
        }

        // Stores all jobs from this booking so they can be accessed later.
        DataStore.allJobs.addAll(booking.getJobs());

        System.out.println("\nBooking confirmed!");

        for (RepairJob job : booking.getJobs()) {
            System.out.println("Generated: " + job);
        }

        calculateAndPrintBill(booking);
    }

    // Works out the total cost of the booking and prints the receipt.
    private void calculateAndPrintBill(Booking booking) {
        double serviceTotal = 0.0;
        int deviceCount = booking.getJobs().size();

        // Adds the cost of every selected service.
        for (RepairJob job : booking.getJobs()) {
            for (Service service : job.getSelectedServices()) {
                serviceTotal += service.getCharge();
            }
        }

        double inspectionTotal = deviceCount * DataStore.INSPECTION_FEE;
        double grossTotal = serviceTotal + inspectionTotal;
        double discount = 0.0;

        // Gives a 10% discount if the gross total is above LKR 25,000.
        if (grossTotal > 25000.0) {
            discount = grossTotal * 0.10;
        }

        double finalBill = grossTotal - discount;

        booking.setTotalBill(finalBill);

        System.out.println("\n REPAIR BILL RECEIPT ");
        System.out.printf("Devices Booked: %d\n", deviceCount);
        System.out.printf("Total Service Charges: LKR %.2f\n", serviceTotal);
        System.out.printf("Inspection Fees (LKR 700.00/device): LKR %.2f\n", inspectionTotal);
        System.out.printf("Gross Total: LKR %.2f\n", grossTotal);

        if (discount > 0) {
            System.out.printf("Discount (10%% applied): -LKR %.2f\n", discount);
        }

        System.out.printf("FINAL PAYABLE BILL: LKR %.2f\n", finalBill);
        System.out.println("----------------------------------------------");
    }

    // Allows customers to check the status of their own repair jobs.
    private void checkJobStatus(Scanner scanner, Customer customer) {
        System.out.print("Enter your Repair Job Number: ");
        String input = scanner.nextLine().trim();

        int jobNum;

        // Checks that the entered job number is a valid integer.
        try {
            jobNum = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid job number. Please enter a valid number.");
            return;
        }

        // Only displays a job if it belongs to the logged-in customer.
        for (RepairJob job : DataStore.allJobs) {
            if (job.getJobNumber() == jobNum
                    && job.getCustomerUsername().equals(customer.getUsername())) {

                System.out.println("Job Status: " + job);
                return;
            }
        }

        System.out.println("No job found under your account with Job Number #" + jobNum);
    }

    // Searches the available services using their IDs.
    private Service findServiceById(String id) {
        for (Service service : DataStore.services) {
            if (service.getServiceId().equalsIgnoreCase(id)) {
                return service;
            }
        }

        return null;
    }
}
