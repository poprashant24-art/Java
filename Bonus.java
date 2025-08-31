import java.util.Scanner;

// Base abstract class
abstract class Employee {
    private String name;
    private double salary;

    // Constructor
    public Employee(String name, double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.name = name;
        this.salary = salary;
    }

    // Encapsulated getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        this.salary = salary;
    }

    // Abstract method for bonus calculation
    public abstract double calculateBonus();
}

// Subclass for permanent employees
class PermanentEmployee extends Employee {
    public PermanentEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10; // 10% bonus
    }
}

// Subclass for contract employees
class ContractEmployee extends Employee {
    public ContractEmployee(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.05; // 5% bonus
    }
}

// Main class
public class Bonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Permanent Employee Input
            System.out.print("Enter permanent employee name: ");
            String permName = sc.nextLine();
            System.out.print("Enter permanent employee salary: ");
            double permSalary = sc.nextDouble();
            PermanentEmployee pe = new PermanentEmployee(permName, permSalary);

            sc.nextLine(); // consume leftover newline

            // Contract Employee Input
            System.out.print("Enter contract employee name: ");
            String contractName = sc.nextLine();
            System.out.print("Enter contract employee salary: ");
            double contractSalary = sc.nextDouble();
            ContractEmployee ce = new ContractEmployee(contractName, contractSalary);

            // Polymorphism demonstration
            Employee[] employees = {pe, ce};

            System.out.println("\n--- Employee Bonuses ---");
            for (Employee emp : employees) {
                System.out.println(emp.getName() + " Bonus: " + emp.calculateBonus());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
