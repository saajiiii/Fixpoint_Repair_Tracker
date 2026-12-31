
package model;

public class Customer {

    private String username;
    private String password;
    private String fullName;

    // Stores the customer's login and personal details.
    public Customer(String username, String password, String fullName) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
    }

    // Returns the customer's username.
    public String getUsername() {
        return username;
    }

    // Returns the customer's password.
    public String getPassword() {
        return password;
    }

    // Returns the customer's full name.
    public String getFullName() {
        return fullName;
    }
}
