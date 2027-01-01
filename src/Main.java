
import model.Customer;
import service.AdminService;
import service.CustomerService;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        AdminService adminService = new AdminService();
        CustomerService customerService = new CustomerService();

        boolean running = true;

        // Keeps the main menu open until the user chooses to exit.
        while (running) {

            System.out.println("\n FIXPOINT MOBILE CARE ");
            System.out.println("1. Admin Login");
            System.out.println("2. Customer Login");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":

                    // Opens the admin menu only after a successful login.
                    if (adminService.login(scanner)) {
                        adminService.showAdminMenu(scanner);
                    }
                    break;

                case "2":

                    // Checks the customer's login details.
                    Customer loggedInCustomer = customerService.login(scanner);

                    // Opens the customer menu if an account is found
                    // and the password is correct.
                    if (loggedInCustomer != null) {
                        customerService.showCustomerMenu(scanner, loggedInCustomer);
                    }
                    break;

                case "0":
                    running = false;
                    System.out.println("System shutting down.");
                    break;

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        // Closes the scanner when the user exits the program.
        scanner.close();
    }
}
