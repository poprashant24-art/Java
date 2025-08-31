// Abstract base class
abstract class Appliance {
    private String name;
    private boolean isOn;

    public Appliance(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Appliance name cannot be null or empty!");
        this.name = name;
        this.isOn = false; // default OFF
    }

    public String getName() { return name; }
    public boolean isOn() { return isOn; }

    // Encapsulated control of state
    protected void setOn(boolean state) { this.isOn = state; }

    // Abstract methods to be implemented by subclasses
    public abstract void turnOn();
    public abstract void turnOff();
}

// Fan subclass
class Fan extends Appliance {
    public Fan(String name) {
        super(name);
    }

    @Override
    public void turnOn() {
        if (isOn()) {
            throw new IllegalStateException(getName() + " is already ON!");
        }
        setOn(true);
        System.out.println(getName() + " (Fan) is now ON.");
    }

    @Override
    public void turnOff() {
        if (!isOn()) {
            throw new IllegalStateException(getName() + " is already OFF!");
        }
        setOn(false);
        System.out.println(getName() + " (Fan) is now OFF.");
    }
}

// Light subclass
class Light extends Appliance {
    public Light(String name) {
        super(name);
    }

    @Override
    public void turnOn() {
        if (isOn()) {
            throw new IllegalStateException(getName() + " is already ON!");
        }
        setOn(true);
        System.out.println(getName() + " (Light) is now ON.");
    }

    @Override
    public void turnOff() {
        if (!isOn()) {
            throw new IllegalStateException(getName() + " is already OFF!");
        }
        setOn(false);
        System.out.println(getName() + " (Light) is now OFF.");
    }
}

// AC subclass
class AC extends Appliance {
    public AC(String name) {
        super(name);
    }

    @Override
    public void turnOn() {
        if (isOn()) {
            throw new IllegalStateException(getName() + " is already ON!");
        }
        setOn(true);
        System.out.println(getName() + " (AC) is now ON.");
    }

    @Override
    public void turnOff() {
        if (!isOn()) {
            throw new IllegalStateException(getName() + " is already OFF!");
        }
        setOn(false);
        System.out.println(getName() + " (AC) is now OFF.");
    }
}

// Main class
public class Applian {
    public static void main(String[] args) {
        try {
            // Polymorphism: array of Appliance references
            Appliance[] appliances = {
                    new Fan("CeilingFan"),
                    new Light("LEDLight"),
                    new AC("RoomAC")
            };

            // Turn ON all appliances
            for (Appliance appliance : appliances) {
                appliance.turnOn();
            }

            System.out.println("-----");

            // Turn OFF all appliances
            for (Appliance appliance : appliances) {
                appliance.turnOff();
            }

            // Uncomment to test exception
            // appliances[0].turnOff(); // will throw exception because it's already OFF

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

