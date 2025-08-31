// Abstract superclass
abstract class Course {
    private String courseCode;
    private int credits;

    public Course(String courseCode, int credits) {
        if (courseCode == null || courseCode.trim().isEmpty())
            throw new IllegalArgumentException("Course code cannot be null or empty!");
        if (credits <= 0)
            throw new IllegalArgumentException("Credits must be positive!");
        this.courseCode = courseCode;
        this.credits = credits;
    }

    // Encapsulation
    public String getCourseCode() { return courseCode; }
    public int getCredits() { return credits; }

    public void setCredits(int credits) {
        if (credits <= 0)
            throw new IllegalArgumentException("Credits must be positive!");
        this.credits = credits;
    }

    // Abstract method
    public abstract int calculateWorkload();
}

// TheoryCourse subclass
class TheoryCourse extends Course {
    public TheoryCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }

    @Override
    public int calculateWorkload() {
        // workload = credits * 3 hours/week
        return getCredits() * 3;
    }
}

// LabCourse subclass
class LabCourse extends Course {
    public LabCourse(String courseCode, int credits) {
        super(courseCode, credits);
    }

    @Override
    public int calculateWorkload() {
        // workload = credits * 2 hours/week (lab-based)
        return getCredits() * 2;
    }
}

public class University {
    // Polymorphism in action
    public static void printCourseInfo(Course course) {
        System.out.println("Course: " + course.getCourseCode()
                + " | Credits: " + course.getCredits()
                + " | Workload: " + course.calculateWorkload() + " hrs/week");
    }

    public static void main(String[] args) {
        try {
            Course theory = new TheoryCourse("CS101", 3);
            Course lab = new LabCourse("CS102L", 2);

            printCourseInfo(theory);
            printCourseInfo(lab);

            // Uncomment to test exception
            // Course invalid = new TheoryCourse("MATH200", -3);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
