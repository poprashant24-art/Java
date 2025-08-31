// Abstract class
abstract class Shape {
    public abstract double calculateArea();
}

// Circle subclass
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius cannot be negative!");
        this.radius = radius;
    }

    public double getRadius() { return radius; }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Rectangle subclass
class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        if (length < 0 || width < 0) throw new IllegalArgumentException("Length/Width cannot be negative!");
        this.length = length;
        this.width = width;
    }

    public double getLength() { return length; }
    public double getWidth() { return width; }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

public class Shapes {
    public static void main(String[] args) {
        try {
            Shape circle = new Circle(5);
            Shape rectangle = new Rectangle(4, 6);

            System.out.println("Circle Area: " + circle.calculateArea());
            System.out.println("Rectangle Area: " + rectangle.calculateArea());

            // Uncomment to test exception
            // Shape invalid = new Circle(-3);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



