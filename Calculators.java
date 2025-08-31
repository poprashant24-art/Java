class Calculator {
    private double num1;
    private double num2;

    // Constructor
    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Encapsulation (Getters and Setters)
    public double getNum1() { return num1; }
    public double getNum2() { return num2; }

    public void setNum1(double num1) { this.num1 = num1; }
    public void setNum2(double num2) { this.num2 = num2; }

    // Method Overloading: Add
    public double add() {
        return num1 + num2;
    }

    public double add(double a, double b) {
        return a + b;
    }

    // Subtract
    public double subtract() {
        return num1 - num2;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    // Multiply
    public double multiply() {
        return num1 * num2;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    // Divide
    public double divide() {
        if (num2 == 0) throw new ArithmeticException("Division by zero is not allowed!");
        return num1 / num2;
    }

    public double divide(double a, double b) {
        if (b == 0) throw new ArithmeticException("Division by zero is not allowed!");
        return a / b;
    }
}

public class Calculators {
    public static void main(String[] args) {
        try {
            // Using constructor values
            Calculator calc1 = new Calculator(10, 5);
            System.out.println("Add (fields): " + calc1.add());
            System.out.println("Subtract (fields): " + calc1.subtract());
            System.out.println("Multiply (fields): " + calc1.multiply());
            System.out.println("Divide (fields): " + calc1.divide());

            // Using overloaded methods with parameters
            Calculator calc2 = new Calculator(0, 0);
            System.out.println("Add (method): " + calc2.add(15, 20));
            System.out.println("Divide (method): " + calc2.divide(20, 4));

            // Uncomment to test exception
            // System.out.println("Divide by zero: " + calc2.divide(10, 0));

        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

