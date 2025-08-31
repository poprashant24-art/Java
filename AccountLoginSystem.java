import java.util.Scanner;

// Abstract base class
abstract class Account {
    private String username;
    private String password;

    // Constructor with validation
    public Account(String username, String password) {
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

    // Abstract login method
    public abstract void login(String inputUsername, String inputPassword);
}

// GoogleAccount subclass
class GoogleAccount extends Account {
    public GoogleAccount(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Google login failed: Incorrect credentials.");
        }
        System.out.println("Google Account " + getUsername() + " logged in successfully.");
    }
}

// FacebookAccount subclass
class FacebookAccount extends Account {
    public FacebookAccount(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Facebook login failed: Incorrect credentials.");
        }
        System.out.println("Facebook Account " + getUsername() + " logged in successfully.");
    }
}

// TwitterAccount subclass
class TwitterAccount extends Account {
    public TwitterAccount(String username, String password) {
        super(username, password);
    }

    @Override
    public void login(String inputUsername, String inputPassword) {
        if (!getUsername().equals(inputUsername) || !getPassword().equals(inputPassword)) {
            throw new IllegalArgumentException("Twitter login failed: Incorrect credentials.");
        }
        System.out.println("Twitter Account " + getUsername() + " logged in successfully.");
    }
}

// Main class
public class AccountLoginSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Create accounts
            GoogleAccount google = new GoogleAccount("googleUser", "google123");
            FacebookAccount facebook = new FacebookAccount("fbUser", "fb123");
            TwitterAccount twitter = new TwitterAccount("twUser", "tw123");

            // Input credentials
            System.out.print("Enter username: ");
            String username = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            // Polymorphism demonstration
            Account[] accounts = {google, facebook, twitter};
            boolean loggedIn = false;

            for (Account acc : accounts) {
                try {
                    acc.login(username, password);
                    loggedIn = true;
                    break; // Stop after successful login
                } catch (IllegalArgumentException e) {
                    // Continue trying next account type
                }
            }

            if (!loggedIn) {
                System.out.println("Login failed: No matching account found.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

