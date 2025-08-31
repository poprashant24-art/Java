// Abstract base class
abstract class Payment {
    private double amount;

    public Payment(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero!");
        }
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    // Abstract method (to be implemented by subclasses)
    public abstract void processPayment();
}

// CreditCard subclass
class CreditCard extends Payment {
    private String cardNumber;

    public CreditCard(double amount, String cardNumber) {
        super(amount);
        if (cardNumber == null || cardNumber.length() != 16) {
            throw new IllegalArgumentException("Invalid Credit Card Number!");
        }
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card payment of Rs." + getAmount()
                + " using card number ending with " + cardNumber.substring(12));
    }
}

// UPI subclass
class UPI extends Payment {
    private String upiId;

    public UPI(double amount, String upiId) {
        super(amount);
        if (upiId == null || !upiId.contains("@")) {
            throw new IllegalArgumentException("Invalid UPI ID!");
        }
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of Rs." + getAmount()
                + " using UPI ID: " + upiId);
    }
}

// NetBanking subclass
class NetBanking extends Payment {
    private String username;

    public NetBanking(double amount, String username) {
        super(amount);
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid NetBanking username!");
        }
        this.username = username;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing NetBanking payment of Rs." + getAmount()
                + " using username: " + username);
    }
}

// Main class
public class Online {
    public static void main(String[] args) {
        try {
            // Polymorphism: all stored in Payment reference
            Payment[] payments = {
                    new CreditCard(5000, "1234567890123456"),
                    new UPI(2000, "user@upi"),
                    new NetBanking(7500, "john_doe")
            };

            // Process all payments
            for (Payment p : payments) {
                p.processPayment();
            }

            // Uncomment to test exceptions
            // Payment invalid = new CreditCard(-1000, "1234"); // invalid amount & card

        } catch (IllegalArgumentException e) {
            System.out.println("Payment Error: " + e.getMessage());
        }
    }
}
