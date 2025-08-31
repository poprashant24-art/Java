// Abstract Class
abstract class Animal {
    private String name;

    public Animal(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Animal name cannot be null or empty!");
        this.name = name;
    }

    // Encapsulation
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Animal name cannot be null or empty!");
        this.name = name;
    }

    // Abstract Method
    public abstract void makeSound();
}

// Dog subclass
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
}

// Cat subclass
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow Meow!");
    }
}

// Cow subclass
class Cow extends Animal {
    public Cow(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Moo Moo!");
    }
}

// Main class
public class Animals  {
    // Method demonstrating polymorphism
    public static void playAnimalSound(Animal animal) {
        animal.makeSound();
    }

    public static void main(String[] args) {
        try {
            Animal dog = new Dog("Buddy");
            Animal cat = new Cat("Whiskers");
            Animal cow = new Cow("Bessie");

            // Polymorphism in action
            playAnimalSound(dog);
            playAnimalSound(cat);
            playAnimalSound(cow);

            // Uncomment to test exception
            // Animal invalid = new Dog("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


