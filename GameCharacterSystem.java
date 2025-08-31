import java.util.Scanner;

// Abstract base class
abstract class Character {
    private String name;
    private int health;
    private String weapon;

    // Constructor with validation
    public Character(String name, int health, String weapon) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (health <= 0) {
            throw new IllegalArgumentException("Health must be positive.");
        }
        if (weapon == null || weapon.isEmpty()) {
            throw new IllegalArgumentException("Weapon cannot be empty.");
        }
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    // Encapsulation: getters and setters
    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health <= 0) {
            throw new IllegalArgumentException("Health must be positive.");
        }
        this.health = health;
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        if (weapon == null || weapon.isEmpty()) {
            throw new IllegalArgumentException("Weapon cannot be empty.");
        }
        this.weapon = weapon;
    }

    // Abstract attack method
    public abstract void attack();
}

// Warrior subclass
class Warrior extends Character {
    public Warrior(String name, int health, String weapon) {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " the Warrior attacks with " + getWeapon() + " dealing heavy damage!");
    }
}

// Mage subclass
class Mage extends Character {
    public Mage(String name, int health, String weapon) {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " the Mage casts a spell with " + getWeapon() + " dealing magical damage!");
    }
}

// Archer subclass
class Archer extends Character {
    public Archer(String name, int health, String weapon) {
        super(name, health, weapon);
    }

    @Override
    public void attack() {
        System.out.println(getName() + " the Archer shoots an arrow with " + getWeapon() + " dealing ranged damage!");
    }
}

// Main class
public class GameCharacterSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Warrior
            System.out.print("Enter Warrior name: ");
            String warriorName = sc.nextLine();
            System.out.print("Enter Warrior health: ");
            int warriorHealth = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Warrior weapon: ");
            String warriorWeapon = sc.nextLine();
            Warrior warrior = new Warrior(warriorName, warriorHealth, warriorWeapon);

            // Input for Mage
            System.out.print("Enter Mage name: ");
            String mageName = sc.nextLine();
            System.out.print("Enter Mage health: ");
            int mageHealth = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Mage weapon: ");
            String mageWeapon = sc.nextLine();
            Mage mage = new Mage(mageName, mageHealth, mageWeapon);

            // Input for Archer
            System.out.print("Enter Archer name: ");
            String archerName = sc.nextLine();
            System.out.print("Enter Archer health: ");
            int archerHealth = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Archer weapon: ");
            String archerWeapon = sc.nextLine();
            Archer archer = new Archer(archerName, archerHealth, archerWeapon);

            // Polymorphism demonstration
            Character[] characters = {warrior, mage, archer};

            System.out.println("\n--- Character Attacks ---");
            for (Character c : characters) {
                c.attack();
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
