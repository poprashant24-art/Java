abstract class Vehicle {
    private String name;
    private int speed;

    public Vehicle(String name, int speed) {
        if (speed < 0) throw new IllegalArgumentException("Speed cannot be negative!");
        this.name = name;
        this.speed = speed;
    }

    public String getName() { return name; }
    public int getSpeed() { return speed; }

    // Abstract method
    public abstract void displayInfo();
}

// Car subclass
class Car extends Vehicle {
    public Car(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.println("Car: " + getName() + ", Speed: " + getSpeed() + " km/h");
    }
}

// Bike subclass
class Bike extends Vehicle {
    public Bike(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.println("Bike: " + getName() + ", Speed: " + getSpeed() + " km/h");
    }
}

public class Vehicles {
    public static void main(String[] args) {
        try {
            Vehicle car = new Car("Toyota", 120);
            Vehicle bike = new Bike("Yamaha", 80);

            car.displayInfo();
            bike.displayInfo();

            // Uncomment to see exception handling
            // Vehicle brokenCar = new Car("OldCar", -50);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



