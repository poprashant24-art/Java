// Abstract class
abstract class Employeee {
    private String name;
    private double baseSalary;

    public Employeee(String name, double baseSalary) {
        if (baseSalary < 0) throw new IllegalArgumentException("Salary cannot be negative!");
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() { return name; }
    public double getBaseSalary() { return baseSalary; }

    // Polymorphic method
    public abstract double calculateSalary();
}

// Manager class
class Manager extends Employeee{
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        if (bonus < 0) throw new IllegalArgumentException("Bonus cannot be negative!");
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

// Developer class
class Developer extends Employeee{
    private double overtimePay;

    public Developer(String name, double baseSalary, double overtimePay) {
        super(name, baseSalary);
        if (overtimePay < 0) throw new IllegalArgumentException("Overtime pay cannot be negative!");
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + overtimePay;
    }
}

public class Employees{
    public static void main(String[] args) {
        try {
            Manager m = new Manager("John", 50000, 10000);
            Developer d = new Developer("Alice", 40000, 5000);

            System.out.println(m.getName() + "'s Salary: " + m.calculateSalary());
            System.out.println(d.getName() + "'s Salary: " + d.calculateSalary());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
