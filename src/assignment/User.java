package assignment;

import java.util.Scanner;

public class User implements UserAction {

    private String userID;
    private String username;
    private String password;
    private String userEmail;
    private String address;
    private String contactNo;

    // Static array to store users
    private static User[] users = new User[100]; // Assuming a maximum of 100 users
    private static int userCount = 0; // To keep track of the number of users
    private static int nextUserID = 1;

    public User() {
    }

    public User(String username, String password, String userEmail, String address, String contactNo) {
        this.userID = generateUserID();
        this.username = username;
        this.password = password;
        this.userEmail = userEmail;
        this.address = address;
        this.contactNo = contactNo;
    }
    public String getUserID() {
        return userID;
    }
    public String getUsername() {
        return username;
    }
    public String getPassword() {
        return password;
    }
    public String getUserEmail() {
        return userEmail;
    }
    public String getAddress() {
        return address;
    }
    public String getContactNo() {
        return contactNo;
    }
    private String generateUserID() {
        return String.format("USER%03d", nextUserID++);
    }
    public void login(Scanner scanner) {
        if (userCount == 0) {
            System.out.println("No users registered. Please register an account first.");
            waitMessage();
            return;
        }
        boolean authentication = false;
        System.out.println("\nLOGIN");
        System.out.println("------");
        while (!authentication) {
            System.out.print("Enter your email: ");
            String inputEmail = scanner.nextLine().toLowerCase();
            System.out.print("Enter your password: ");
            String inputPassword = scanner.nextLine();

            for (int i = 0; i < userCount; i++) {
                if (users[i].getUserEmail().equals(inputEmail) && users[i].getPassword().equals(inputPassword)) {
                    System.out.println("Login successful!");
                    this.username = users[i].username;
                    this.userID = users[i].userID;
                    this.password = users[i].password;
                    this.userEmail = users[i].userEmail;
                    this.address = users[i].address;
                    this.contactNo = users[i].contactNo;
                    authentication = true;
                    break;
                }
            }

            if (!authentication) {
                System.out.println("Invalid email or password.");
                waitMessage();
            }
        }
    }
    public void register(Scanner scanner) {
        boolean valid = false;
        System.out.println("REGISTER ACCOUNT");
        System.out.println("----------------");
        while (!valid) {
            while (true) {
                System.out.print("Enter name: ");
                this.username = scanner.nextLine();
                if (this.username.isEmpty()) {
                    System.out.println("Name cannot be empty. Please enter name again.");
                } else if (!this.username.matches("^[a-zA-Z\\s]+$")) {
                    System.out.println("Name cannot contain number and special character!");
                } else {
                    break;
                }
            }
            while (true) {
                System.out.print("Enter contact number: ");
                this.contactNo = scanner.nextLine();
                if (this.contactNo.isEmpty()) {
                    System.out.println("Contact number cannot be empty. Please enter again.");
                } else if (!this.contactNo.matches("^01\\d{8,9}$")) {
                    System.out.println("Contact number must be 10 or 11 digits number and start with 01. Please enter again.");
                } else {
                    break;
                }
            }
            while (true) {
                System.out.print("Enter Address: ");
                this.address = scanner.nextLine();
                if (this.address.isEmpty()) {
                    System.out.println("Address cannot be empty. Please enter a valid address.");

                } else {
                    break;
                }
            }
            while (true) {
                System.out.print("Enter Email: ");
                this.userEmail = scanner.nextLine().toLowerCase();
                if (this.userEmail.isEmpty()) {
                    System.out.println("Email cannot be empty. Please enter a valid Email.");

                } else if (!this.userEmail.matches("^[a-zA-Z0-9]+@(gmail\\.com|hotmail\\.com)$")) {
                    System.out.println("Email must be a valid address ending with @gmail.com or @hotmail.com and only contain alphanumeric characters.");

                } else if (isEmailExists(userEmail)) {
                    System.out.println("Email already exists. Please enter a different email.");
                } else {
                    break;
                }
            }
            while (true) {
                System.out.print("Enter your password: ");
                this.password = scanner.nextLine();
                if (this.password.isEmpty()) {
                    System.out.println("Password cannot be empty. Please enter a valid password.");
                } else if (this.password.length() < 8) {
                    System.out.println("Password cannot less than 8 characters.");
                } else {
                    break;
                }
            }
            valid = true;
        }
        User newUser = new User(username, password, userEmail, address, contactNo);
        // Add the new user to the array and increment the user count
        users[userCount++] = newUser;
        waitMessage();
        System.out.println("Register Successful.");
        System.out.println("UserID: " + newUser.getUserID());
        System.out.println("Name: " + username);
        System.out.println("Contact Number: " + contactNo);
        System.out.println("Email: " + userEmail);
        System.out.println("Address: " + address);
        
        waitMessage();
    }
    public void displayUser() {
        if (userCount == 0) {
            System.out.println("No users are registered yet.");
            return;
        }
        System.out.println("\nRegistered Users:");
        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-20s %-15s %-20s\n", "UserID", "Username", "Email", "Contact No", "Address");
        System.out.println("----------------------------------------------------------------------------");
        for (int i = 0; i < userCount; i++) {
            User user = users[i];
            System.out.printf("%-10s %-20s %-20s %-15s %-20s\n",
                    user.getUserID(),
                    user.getUsername(),
                    user.getUserEmail(),
                    user.getContactNo(),
                    user.getAddress() != null ? user.getAddress() : "N/A");
        }
        System.out.println("----------------------------------------------------------------------------");
    }
    // Method to check if the user ID already exists
    private boolean isEmailExists(String email) {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }
    public static void waitMessage() {
        System.out.println("Press Enter to continue...");
        Scanner scanner = new Scanner(System.in);
        scanner.nextLine(); // Wait for the user to press Enter
    }
    @Override
    public String toString() {
        return "Welcome "+ username;
    }
}