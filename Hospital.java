// Abstract class
abstract class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be null or empty!");
        if (age <= 0)
            throw new IllegalArgumentException("Age must be positive!");
        this.name = name;
        this.age = age;
    }

    // Encapsulation
    public String getName() { return name; }
    public int getAge() { return age; }

    public abstract void displayInfo();  // Abstract method
}

// Doctor subclass
class Doctor extends Person {
    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        if (specialization == null || specialization.trim().isEmpty())
            throw new IllegalArgumentException("Specialization cannot be null or empty!");
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }

    @Override
    public void displayInfo() {
        System.out.println("Doctor: " + getName() +
                ", Age: " + getAge() +
                ", Specialization: " + specialization);
    }
}

// Patient subclass
class Patient extends Person {
    private String disease;

    public Patient(String name, int age, String disease) {
        super(name, age);
        if (disease == null || disease.trim().isEmpty())
            throw new IllegalArgumentException("Disease cannot be null or empty!");
        this.disease = disease;
    }

    public String getDisease() { return disease; }

    @Override
    public void displayInfo() {
        System.out.println("Patient: " + getName() +
                ", Age: " + getAge() +
                ", Disease: " + disease);
    }
}

// Main class
public class Hospital {
    public static void main(String[] args) {
        try {
            Person doctor = new Doctor("Dr. Smith", 45, "Cardiology");
            Person patient = new Patient("Alice", 30, "Flu");

            doctor.displayInfo();
            patient.displayInfo();

            // Uncomment to test exception:
            // Person invalidPatient = new Patient("", -5, "");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

