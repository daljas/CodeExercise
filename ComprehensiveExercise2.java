import java.util.Scanner;

public class ComprehensiveExercise2 {

    static class User {
        protected String username;
        protected String email;
        protected String password;

        public User(String username, String email, String password) {
            this.username = username;
            this.email = email;
            this.password = password;
        }

        public void displayInfo() {
            System.out.println("Username: " + username + " | Email: " + maskEmail() + " | Admin: " + (this instanceof AdminUser ? "Yes" : "No"));
        }

        public static boolean isValidEmail(String email) {
            return email.contains("@") && email.contains(".");
        }

        public boolean login(String password) {
            return this.password.equals(password);
        }

        public String maskEmail() {
            int atIndex = email.indexOf('@');
            if (atIndex == -1) return email;
            String local = email.substring(0, atIndex);
            String domain = email.substring(atIndex);
            if (local.length() > 1) {
                return local.charAt(0) + "***" + domain;
            } else {
                return local + "***" + domain;
            }
        }
    }

    static class AdminUser extends User {
        private String adminCode;

        public AdminUser(String username, String email, String password, String adminCode) {
            super(username, email, password);
            this.adminCode = adminCode;
        }
    }

    static class RegularUser extends User {
        public RegularUser(String username, String email, String password) {
            super(username, email, password);
        }
    }

    public static void main(String[] args) {
        User[] users = new User[20];
        int userCount = 0;
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1 - Enter a new user");
            System.out.println("2 - List all users");
            System.out.println("3 - Lookup user by username");
            System.out.println("4 - Check validity of an email");
            System.out.println("5 - Login to the system");
            System.out.println("6 - Exit program");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter user type (Admin/Regular): ");
                    String type = scanner.nextLine();
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    if (!User.isValidEmail(email)) {
                        System.out.println("Invalid email. User not stored.");
                        break;
                    }
                    if (type.equalsIgnoreCase("Admin")) {
                        System.out.print("Admin Code: ");
                        String adminCode = scanner.nextLine();
                        users[userCount++] = new AdminUser(username, email, password, adminCode);
                    } else {
                        users[userCount++] = new RegularUser(username, email, password);
                    }
                    System.out.println("User added successfully.");
                    break;
                case 2:
                    for (int i = 0; i < userCount; i++) {
                        users[i].displayInfo();
                    }
                    break;
                case 3:
                    System.out.print("Enter username: ");
                    String lookupUsername = scanner.nextLine();
                    boolean found = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i].username.equals(lookupUsername)) {
                            users[i].displayInfo();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("User not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter email: ");
                    String checkEmail = scanner.nextLine();
                    System.out.println(User.isValidEmail(checkEmail) ? "Valid" : "Invalid");
                    break;
                case 5:
                    System.out.print("Username: ");
                    String loginUsername = scanner.nextLine();
                    System.out.print("Password: ");
                    String loginPassword = scanner.nextLine();
                    boolean userFound = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i].username.equals(loginUsername)) {
                            userFound = true;
                            if (users[i].login(loginPassword)) {
                                System.out.println("Login successful");
                            } else {
                                System.out.println("Invalid password");
                            }
                            break;
                        }
                    }
                    if (!userFound) {
                        System.out.println("User not found");
                    }
                    break;
                case 6:
                    System.out.println("Exiting program.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
