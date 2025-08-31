import java.util.Scanner;

// Base class
abstract class Transport {
    private double distance; // in kilometers

    // Constructor with validation
    public Transport(double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Distance must be positive.");
        }
        this.distance = distance;
    }

    // Encapsulation: getter and setter
    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        if (distance <= 0) {
            throw new IllegalArgumentException("Distance must be positive.");
        }
        this.distance = distance;
    }

    // Abstract method to calculate fare
    public abstract double calculateFare();
}

// Bus subclass
class Bus extends Transport {
    public Bus(double distance) {
        super(distance);
    }

    @Override
    public double calculateFare() {
        double farePerKm = 1.5; // Example fare per km
        return getDistance() * farePerKm;
    }
}

// Train subclass
class Train extends Transport {
    public Train(double distance) {
        super(distance);
    }

    @Override
    public double calculateFare() {
        double farePerKm = 2.0; // Example fare per km
        return getDistance() * farePerKm;
    }
}

// Taxi subclass
class Taxi extends Transport {
    public Taxi(double distance) {
        super(distance);
    }

    @Override
    public double calculateFare() {
        double baseFare = 5.0; // base fare
        double farePerKm = 3.0; // per km fare
        return baseFare + getDistance() * farePerKm;
    }
}

// Main class
public class TransportFareCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Bus
            System.out.print("Enter distance for Bus (km): ");
            double busDistance = sc.nextDouble();
            Bus bus = new Bus(busDistance);

            // Input for Train
            System.out.print("Enter distance for Train (km): ");
            double trainDistance = sc.nextDouble();
            Train train = new Train(trainDistance);

            // Input for Taxi
            System.out.print("Enter distance for Taxi (km): ");
            double taxiDistance = sc.nextDouble();
            Taxi taxi = new Taxi(taxiDistance);

            // Polymorphism demonstration
            Transport[] transports = {bus, train, taxi};

            System.out.println("\n--- Fare Details ---");
            for (Transport t : transports) {
                System.out.println(t.getClass().getSimpleName() + " Fare: $" + t.calculateFare());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
