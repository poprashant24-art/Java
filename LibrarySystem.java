import java.util.Scanner;

// Abstract base class
abstract class LibraryMember {
    private String name;
    private int booksBorrowed;
    private int borrowLimit;

    // Constructor with validation
    public LibraryMember(String name, int borrowLimit) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (borrowLimit <= 0) {
            throw new IllegalArgumentException("Borrow limit must be positive.");
        }
        this.name = name;
        this.borrowLimit = borrowLimit;
        this.booksBorrowed = 0;
    }

    // Encapsulation: getters and setters
    public String getName() {
        return name;
    }

    public int getBooksBorrowed() {
        return booksBorrowed;
    }

    public void setBooksBorrowed(int booksBorrowed) {
        this.booksBorrowed = booksBorrowed;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    // Abstract method
    public abstract void borrowBook() throws Exception;
}

// Student subclass
class Student extends LibraryMember {
    public Student(String name) {
        super(name, 5); // Student can borrow max 5 books
    }

    @Override
    public void borrowBook() throws Exception {
        if (getBooksBorrowed() >= getBorrowLimit()) {
            throw new Exception("Student " + getName() + " has reached borrowing limit!");
        }
        setBooksBorrowed(getBooksBorrowed() + 1);
        System.out.println("Student " + getName() + " borrowed a book. Total borrowed: " + getBooksBorrowed());
    }
}

// Teacher subclass
class Teacher extends LibraryMember {
    public Teacher(String name) {
        super(name, 10); // Teacher can borrow max 10 books
    }

    @Override
    public void borrowBook() throws Exception {
        if (getBooksBorrowed() >= getBorrowLimit()) {
            throw new Exception("Teacher " + getName() + " has reached borrowing limit!");
        }
        setBooksBorrowed(getBooksBorrowed() + 1);
        System.out.println("Teacher " + getName() + " borrowed a book. Total borrowed: " + getBooksBorrowed());
    }
}

// Guest subclass
class Guest extends LibraryMember {
    public Guest(String name) {
        super(name, 2); // Guest can borrow max 2 books
    }

    @Override
    public void borrowBook() throws Exception {
        if (getBooksBorrowed() >= getBorrowLimit()) {
            throw new Exception("Guest " + getName() + " has reached borrowing limit!");
        }
        setBooksBorrowed(getBooksBorrowed() + 1);
        System.out.println("Guest " + getName() + " borrowed a book. Total borrowed: " + getBooksBorrowed());
    }
}

// Main class
public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input for Student
            System.out.print("Enter Student name: ");
            String studentName = sc.nextLine();
            Student student = new Student(studentName);

            // Input for Teacher
            System.out.print("Enter Teacher name: ");
            String teacherName = sc.nextLine();
            Teacher teacher = new Teacher(teacherName);

            // Input for Guest
            System.out.print("Enter Guest name: ");
            String guestName = sc.nextLine();
            Guest guest = new Guest(guestName);

            // Polymorphism demonstration
            LibraryMember[] members = {student, teacher, guest};

            System.out.println("\n--- Borrow Books ---");
            for (LibraryMember member : members) {
                try {
                    // Each member borrows books until limit
                    for (int i = 0; i < member.getBorrowLimit() + 1; i++) {
                        member.borrowBook();
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}

