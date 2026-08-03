import java.util.ArrayList;

/**
 * Represents a student with an ID, name, and subject marks.
 */
public class Student {
    private int id;
    private String name;
    private ArrayList<Integer> marks;

    /**
     * Creates a new student record.
     *
     * @param id the student's unique identifier
     * @param name the student's name
     * @param marks the student's marks for each subject
     */
    public Student(int id, String name, ArrayList<Integer> marks) throws InvalidMarkException {
        this.id = id;
        this.name = name;
        this.marks = marks == null ? new ArrayList<>() : new ArrayList<>(marks);

        for (int mark : this.marks) {
            if (mark < 0 || mark > 100) {
                throw new InvalidMarkException("Marks must be between 0 and 100.");
            }
        }
    }

    /**
     * Returns the student's ID.
     *
     * @return the student ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the student's name.
     *
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the student's marks.
     *
     * @return a list of subject marks
     */
    public ArrayList<Integer> getMarks() {
        return new ArrayList<>(marks);
    }

    /**
     * Calculates the sum of all subject marks.
     *
     * @return the total marks
     */
    public int getTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    /**
     * Calculates the average of the student's marks.
     *
     * @return the average mark
     */
    public double getAverage() {
        if (marks.isEmpty()) {
            return 0.0;
        }
        return getTotal() / (double) marks.size();
    }

    /**
     * Determines the letter grade based on the student's average marks.
     *
     * @return the grade as a letter (A, B, C, D, or F)
     */
    public String getGrade() {
        double average = getAverage();
        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 40) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Returns a formatted string representation of the student record.
     *
     * @return a formatted summary of the student's details
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name
                + ", Total: " + getTotal() + ", Average: " + getAverage()
                + ", Grade: " + getGrade();
    }
}
