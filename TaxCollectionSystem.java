import java.util.Scanner;

// Abstract base class
abstract class TaxPayer {
    private String name;
    private double income;

    // Constructor with validation
    public TaxPayer(String name, double income) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative.");
        }
        this.name = name;
        this.income = income;
    }

    // Encapsulation: getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        if (income < 0) {
            throw new IllegalArgumentException("Income cannot be negative.");
        }
        this.income = income;
    }

    // Abstract method for tax calculation
    public abstract double calculateTax();
}

// Individual taxpayer subclass
class Individual extends TaxPayer {
    public Individual(String name, double income) {
        super(name, income);
    }

    @Override
    public double calculateTax() {
        // Example: 10% tax for individuals
        return getIncome() * 0.10;
    }
}

// Business taxpayer subclass
class Business extends TaxPayer {
    public Business(String name, double income) {
        super(name, income);
    }

    @Override
    public double calculateTax() {
        // Example: 20% tax for businesses
        return getIncome() * 0.20;
    }
}

// Freelancer taxpayer subclass
class Freelancer extends TaxPayer {
    public Freelancer(String name, double income) {
        super(name, income);
    }

    @Override
    public double calculateTax() {
        // Example: 15% tax for freelancers
        return getIncome() * 0.15;
    }
}

// Main class
public class TaxCollectionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Individual
            System.out.print("Enter Individual's name: ");
            String indName = sc.nextLine();
            System.out.print("Enter Individual's income: ");
            double indIncome = sc.nextDouble();
            Individual individual = new Individual(indName, indIncome);

            sc.nextLine(); // consume leftover newline

            // Input for Business
            System.out.print("Enter Business name: ");
            String busName = sc.nextLine();
            System.out.print("Enter Business income: ");
            double busIncome = sc.nextDouble();
            Business business = new Business(busName, busIncome);

            sc.nextLine(); // consume leftover newline

            // Input for Freelancer
            System.out.print("Enter Freelancer's name: ");
            String freeName = sc.nextLine();
            System.out.print("Enter Freelancer's income: ");
            double freeIncome = sc.nextDouble();
            Freelancer freelancer = new Freelancer(freeName, freeIncome);

            // Polymorphism demonstration
            TaxPayer[] taxpayers = {individual, business, freelancer};

            System.out.println("\n--- Tax Details ---");
            for (TaxPayer t : taxpayers) {
                System.out.println(t.getName() + "'s Tax: " + t.calculateTax());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

