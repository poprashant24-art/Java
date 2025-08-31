import java.util.Scanner;

// Abstract base class
abstract class InsurancePolicy {
    private String policyHolderName;
    private int age;
    private double coverageAmount;

    // Constructor with validation
    public InsurancePolicy(String policyHolderName, int age, double coverageAmount) {
        if (policyHolderName == null || policyHolderName.isEmpty()) {
            throw new IllegalArgumentException("Policy holder name cannot be empty.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }
        if (coverageAmount <= 0) {
            throw new IllegalArgumentException("Coverage amount must be positive.");
        }
        this.policyHolderName = policyHolderName;
        this.age = age;
        this.coverageAmount = coverageAmount;
    }

    // Encapsulation: getters and setters
    public String getPolicyHolderName() {
        return policyHolderName;
    }

    public int getAge() {
        return age;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    // Abstract method to calculate premium
    public abstract double calculatePremium();
}

// Health Insurance subclass
class HealthInsurance extends InsurancePolicy {
    public HealthInsurance(String policyHolderName, int age, double coverageAmount) {
        super(policyHolderName, age, coverageAmount);
    }

    @Override
    public double calculatePremium() {
        double baseRate = 0.05; // 5% of coverage
        if (getAge() > 50) {
            baseRate += 0.02; // Additional 2% for age > 50
        }
        return getCoverageAmount() * baseRate;
    }
}

// Life Insurance subclass
class LifeInsurance extends InsurancePolicy {
    public LifeInsurance(String policyHolderName, int age, double coverageAmount) {
        super(policyHolderName, age, coverageAmount);
    }

    @Override
    public double calculatePremium() {
        double baseRate = 0.06; // 6% of coverage
        if (getAge() > 40) {
            baseRate += 0.03; // Additional 3% for age > 40
        }
        return getCoverageAmount() * baseRate;
    }
}

// Travel Insurance subclass
class TravelInsurance extends InsurancePolicy {
    public TravelInsurance(String policyHolderName, int age, double coverageAmount) {
        super(policyHolderName, age, coverageAmount);
    }

    @Override
    public double calculatePremium() {
        double baseRate = 0.02; // 2% of coverage
        if (getAge() > 60) {
            baseRate += 0.03; // Additional 3% for age > 60
        }
        return getCoverageAmount() * baseRate;
    }
}

// Main class
public class InsurancePolicySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Health Insurance
            System.out.print("Enter Health Insurance holder name: ");
            String healthName = sc.nextLine();
            System.out.print("Enter age: ");
            int healthAge = sc.nextInt();
            System.out.print("Enter coverage amount: ");
            double healthCoverage = sc.nextDouble();
            HealthInsurance healthPolicy = new HealthInsurance(healthName, healthAge, healthCoverage);

            sc.nextLine(); // consume leftover newline

            // Input for Life Insurance
            System.out.print("Enter Life Insurance holder name: ");
            String lifeName = sc.nextLine();
            System.out.print("Enter age: ");
            int lifeAge = sc.nextInt();
            System.out.print("Enter coverage amount: ");
            double lifeCoverage = sc.nextDouble();
            LifeInsurance lifePolicy = new LifeInsurance(lifeName, lifeAge, lifeCoverage);

            sc.nextLine(); // consume leftover newline

            // Input for Travel Insurance
            System.out.print("Enter Travel Insurance holder name: ");
            String travelName = sc.nextLine();
            System.out.print("Enter age: ");
            int travelAge = sc.nextInt();
            System.out.print("Enter coverage amount: ");
            double travelCoverage = sc.nextDouble();
            TravelInsurance travelPolicy = new TravelInsurance(travelName, travelAge, travelCoverage);

            // Polymorphism demonstration
            InsurancePolicy[] policies = {healthPolicy, lifePolicy, travelPolicy};

            System.out.println("\n--- Insurance Premium Details ---");
            for (InsurancePolicy policy : policies) {
                System.out.println(policy.getClass().getSimpleName() + " for " + policy.getPolicyHolderName() +
                        " Premium: $" + policy.calculatePremium());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

