import java.util.Scanner;

// Abstract base class
abstract class Notification {
    private String recipient;
    private String message;

    // Constructor with validation
    public Notification(String recipient, String message) {
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be empty.");
        }
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        this.recipient = recipient;
        this.message = message;
    }

    // Encapsulated getters and setters
    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        if (recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Recipient cannot be empty.");
        }
        this.recipient = recipient;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        this.message = message;
    }

    // Abstract method to be implemented by subclasses
    public abstract void send();
}

// Subclass for Email
class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending EMAIL to " + getRecipient() + ": " + getMessage());
    }
}

// Subclass for SMS
class SMSNotification extends Notification {
    public SMSNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + getRecipient() + ": " + getMessage());
    }
}

// Subclass for Push Notification
class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public void send() {
        System.out.println("Sending PUSH notification to " + getRecipient() + ": " + getMessage());
    }
}

// Main class
public class NotificationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Email
            System.out.print("Enter Email recipient: ");
            String emailRecipient = sc.nextLine();
            System.out.print("Enter Email message: ");
            String emailMessage = sc.nextLine();
            EmailNotification email = new EmailNotification(emailRecipient, emailMessage);

            // Input for SMS
            System.out.print("Enter SMS recipient: ");
            String smsRecipient = sc.nextLine();
            System.out.print("Enter SMS message: ");
            String smsMessage = sc.nextLine();
            SMSNotification sms = new SMSNotification(smsRecipient, smsMessage);

            // Input for Push Notification
            System.out.print("Enter Push recipient: ");
            String pushRecipient = sc.nextLine();
            System.out.print("Enter Push message: ");
            String pushMessage = sc.nextLine();
            PushNotification push = new PushNotification(pushRecipient, pushMessage);

            // Polymorphism demonstration
            Notification[] notifications = {email, sms, push};

            System.out.println("\n--- Sending Notifications ---");
            for (Notification n : notifications) {
                n.send();
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

