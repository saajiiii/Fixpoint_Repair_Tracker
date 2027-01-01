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

    // Displays the options available to a logged-in customer.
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
                    System.out.println("Job status tracking coming in next update...");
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

    // Shows all repair services currently available.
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

    // Handles the booking process, allowing a customer to add
    // multiple devices and choose different services for each one.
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

            // The customer can add or remove services until they confirm
            // their selection by entering DONE.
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

                    // removeIf checks the selected list and removes
                    // services whose IDs match the one entered.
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

            // Once the customer confirms the services, a repair job
            // is created for the device and added to the booking.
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

        // Save all repair jobs from this booking in the main job list.
        DataStore.allJobs.addAll(booking.getJobs());

        System.out.println("\nBooking confirmed!");

        for (RepairJob job : booking.getJobs()) {
            System.out.println("Generated: " + job);
        }
    }

    // Searches for a repair service using its ID.
    // Returns the matching service, or null if it does not exist.
    private Service findServiceById(String id) {
        for (Service service : DataStore.services) {
            if (service.getServiceId().equalsIgnoreCase(id)) {
                return service;
            }
        }

        return null;
    }
}
