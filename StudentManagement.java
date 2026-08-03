import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A console-based student management program that collects student information,
 * calculates totals, averages, and grades, and provides search and sorting features.
 */
public class StudentManagement {

    static final String DATA_FILE = "students.txt";

    /**
     * Reads an integer input from the user and re-prompts until a valid whole number is entered.
     *
     * @param sc the scanner used to read input
     * @param prompt the message shown to the user before input
     * @return the validated integer value
     */
    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.nextLine();
            } else {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
        }
    }

    /**
     * Reads a mark from the user and re-prompts until it is a valid value between 0 and 100.
     *
     * @param sc the scanner used to read input
     * @param prompt the message shown to the user before input
     * @return the validated mark
     */
    static int readMark(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a numeric mark between 0 and 100.");
                sc.nextLine();
            } else {
                int mark = sc.nextInt();
                sc.nextLine();
                if (mark >= 0 && mark <= 100) {
                    return mark;
                }
                System.out.println("Invalid mark. Please enter a value between 0 and 100.");
            }
        }
    }

    /**
     * Displays all student records stored in the list.
     *
     * @param students the list of students to display
     */
    static void displayStudents(ArrayList<Student> students) {
        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    /**
     * Finds the student with the highest average among the provided students.
     *
     * @param students the list of students to evaluate
     * @return the student with the highest average
     */
    static Student findTopper(ArrayList<Student> students) {
        Student topper = students.get(0);
        for (Student student : students) {
            if (student.getAverage() > topper.getAverage()) {
                topper = student;
            }
        }
        return topper;
    }

    /**
     * Searches for a student by their ID.
     *
     * @param students the list of students to search
     * @param searchId the ID to look for
     * @return the matching student, or null if no match is found
     */
    static Student findStudentById(ArrayList<Student> students, int searchId) throws StudentNotFoundException {
        for (Student student : students) {
            if (student.getId() == searchId) {
                return student;
            }
        }
        throw new StudentNotFoundException("Student with ID " + searchId + " not found.");
    }

    /**
     * Returns a copy of the students sorted in descending order by average marks.
     *
     * @param students the list of students to sort
     * @return a sorted copy of the student list
     */
    static ArrayList<Student> sortStudentsByAverage(ArrayList<Student> students) {
        ArrayList<Student> sortedStudents = new ArrayList<>(students);
        sortedStudents.sort((first, second) -> Double.compare(second.getAverage(), first.getAverage()));
        return sortedStudents;
    }

    /**
     * Displays the students sorted in descending order by average marks.
     *
     * @param students the list of students to sort and display
     */
    static void displaySortedByAverage(ArrayList<Student> students) {
        ArrayList<Student> sortedStudents = sortStudentsByAverage(students);

        System.out.println("\n--- Sorted by Average Marks (Descending) ---");
        for (int i = 0; i < sortedStudents.size(); i++) {
            System.out.println((i + 1) + ". " + sortedStudents.get(i));
        }
    }

    /**
     * Loads student records from a text file if the file exists.
     *
     * @param fileName the name of the file to read from
     * @return a list of students loaded from the file
     */
    static ArrayList<Student> loadStudentsFromFile(String fileName) {
        Path path = Path.of(fileName);
        if (!Files.exists(path)) {
            return new ArrayList<>();
        }

        ArrayList<Student> loadedStudents = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",");
                if (parts.length < 3) {
                    continue;
                }

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                ArrayList<Integer> marks = new ArrayList<>();
                for (int i = 2; i < parts.length; i++) {
                    marks.add(Integer.parseInt(parts[i].trim()));
                }

                try {
                    loadedStudents.add(new Student(id, name, marks));
                } catch (InvalidMarkException e) {
                    System.out.println("Skipping invalid student record: " + e.getMessage());
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Unable to load saved student data: " + e.getMessage());
        }

        return loadedStudents;
    }

    /**
     * Saves the current student records to a text file.
     *
     * @param students the students to save
     * @param fileName the name of the file to write to
     */
    static void saveStudentsToFile(ArrayList<Student> students, String fileName) {
        Path path = Path.of(fileName);
        List<String> lines = new ArrayList<>();

        for (Student student : students) {
            StringBuilder line = new StringBuilder();
            line.append(student.getId()).append(",").append(student.getName());
            for (int mark : student.getMarks()) {
                line.append(",").append(mark);
            }
            lines.add(line.toString());
        }

        try {
            Files.write(path, lines, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Students saved to " + fileName);
        } catch (IOException e) {
            System.out.println("Unable to save student data: " + e.getMessage());
        }
    }

    /**
     * Starts the student management program and handles user interaction.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(StudentManagementGUI::new);
    }
}
