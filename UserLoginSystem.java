import java.util.Scanner;

// Abstract base class
abstract class User {
    private String username;
    private String password;

    // Constructor with validation
    public User(String username, String password) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        this.username = username;
        this.password = password;
    }

    // Encapsulated getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }
        this.password = password;
    }

    // Abstract method for login
    public abstract void login(String inputUsername, String inputPassword);
}

// Admin subclass
class Admin extends User {
    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Admin login failed: Incorrect credentials.");
        }
        System.out.println("Admin " + getUsername() + " logged in successfully.");
    }
}

// Editor subclass
class Editor extends User {
    public Editor(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Editor login failed: Incorrect credentials.");
        }
        System.out.println("Editor " + getUsername() + " logged in successfully.");
    }
}

// Viewer subclass
class Viewer extends User {
    public Viewer(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Viewer login failed: Incorrect credentials.");
        }
        System.out.println("Viewer " + getUsername() + " logged in successfully.");
    }
}

// Main class
public class UserLoginSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Create users
            Admin admin = new Admin("admin1", "admin123");
            Editor editor = new Editor("editor1", "editor123");
            Viewer viewer = new Viewer("viewer1", "viewer123");

            // Input credentials
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            // Polymorphism demonstration
            User[] users = {admin, editor, viewer};
            boolean loggedIn = false;
            for (User u : users) {
                try {
                    u.login(username, password);
                    loggedIn = true;
                    break; // Stop after successful login
                } catch (IllegalArgumentException e) {
                    // Continue trying next user type
                }
            }

            if (!loggedIn) {
                System.out.println("Login failed: No matching user found.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
