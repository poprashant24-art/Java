import java.util.Scanner;

// Abstract base class
abstract class Loan {
    private String borrowerName;
    private double loanAmount;

    // Constructor with validation
    public Loan(String borrowerName, double loanAmount) {
        if (borrowerName == null || borrowerName.isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive.");
        }
        this.borrowerName = borrowerName;
        this.loanAmount = loanAmount;
    }

    // Encapsulation: getters and setters
    public String getBorrowerName() {
        return borrowerName;
    }

    public void setBorrowerName(String borrowerName) {
        if (borrowerName == null || borrowerName.isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty.");
        }
        this.borrowerName = borrowerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        if (loanAmount <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive.");
        }
        this.loanAmount = loanAmount;
    }

    // Abstract method for interest calculation
    public abstract double calculateInterest();
}

// Subclass for Home Loan
class HomeLoan extends Loan {
    public HomeLoan(String borrowerName, double loanAmount) {
        super(borrowerName, loanAmount);
    }

    @Override
    public double calculateInterest() {
        // Example: 7% interest for Home Loan
        return getLoanAmount() * 0.07;
    }
}

// Subclass for Car Loan
class CarLoan extends Loan {
    public CarLoan(String borrowerName, double loanAmount) {
        super(borrowerName, loanAmount);
    }

    @Override
    public double calculateInterest() {
        // Example: 9% interest for Car Loan
        return getLoanAmount() * 0.09;
    }
}

// Subclass for Education Loan
class EducationLoan extends Loan {
    public EducationLoan(String borrowerName, double loanAmount) {
        super(borrowerName, loanAmount);
    }

    @Override
    public double calculateInterest() {
        // Example: 5% interest for Education Loan
        return getLoanAmount() * 0.05;
    }
}

// Main class
public class LoanProcessingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Home Loan
            System.out.print("Enter borrower name for Home Loan: ");
            String homeName = sc.nextLine();
            System.out.print("Enter Home Loan amount: ");
            double homeAmount = sc.nextDouble();
            HomeLoan homeLoan = new HomeLoan(homeName, homeAmount);

            sc.nextLine(); // consume leftover newline

            // Input for Car Loan
            System.out.print("Enter borrower name for Car Loan: ");
            String carName = sc.nextLine();
            System.out.print("Enter Car Loan amount: ");
            double carAmount = sc.nextDouble();
            CarLoan carLoan = new CarLoan(carName, carAmount);

            sc.nextLine(); // consume leftover newline

            // Input for Education Loan
            System.out.print("Enter borrower name for Education Loan: ");
            String eduName = sc.nextLine();
            System.out.print("Enter Education Loan amount: ");
            double eduAmount = sc.nextDouble();
            EducationLoan eduLoan = new EducationLoan(eduName, eduAmount);

            // Demonstrating polymorphism
            Loan[] loans = {homeLoan, carLoan, eduLoan};

            System.out.println("\n--- Loan Interest Details ---");
            for (Loan loan : loans) {
                System.out.println(loan.getBorrowerName() + "'s Loan Interest: " + loan.calculateInterest());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

