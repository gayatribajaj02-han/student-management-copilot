import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void studentCalculatesTotalAverageAndGrade() throws Exception {
        Student student = new Student(101, "Alice", new ArrayList<>(java.util.List.of(90, 80, 85)));

        assertEquals(255, student.getTotal());
        assertEquals(85.0, student.getAverage());
        assertEquals("B", student.getGrade());
    }

    @Test
    void studentWithPerfectMarksGetsGradeA() throws Exception {
        Student student = new Student(102, "Bob", new ArrayList<>(java.util.List.of(100, 100, 100)));

        assertEquals(300, student.getTotal());
        assertEquals(100.0, student.getAverage());
        assertEquals("A", student.getGrade());
    }

    @Test
    void studentWithLowMarksGetsGradeF() throws Exception {
        Student student = new Student(103, "Carol", new ArrayList<>(java.util.List.of(10, 20, 30)));

        assertEquals(60, student.getTotal());
        assertEquals(20.0, student.getAverage());
        assertEquals("F", student.getGrade());
    }

    @Test
    void findTopperReturnsStudentWithHighestAverage() throws Exception {
        ArrayList<Student> students = new ArrayList<>(java.util.List.of(
                new Student(1, "A", new ArrayList<>(java.util.List.of(70, 80, 90))),
                new Student(2, "B", new ArrayList<>(java.util.List.of(90, 90, 90))),
                new Student(3, "C", new ArrayList<>(java.util.List.of(60, 65, 70)))
        ));

        Student topper = StudentManagement.findTopper(students);

        assertEquals(2, topper.getId());
        assertEquals("B", topper.getName());
    }

    @Test
    void findStudentByIdReturnsMatchingStudent() throws Exception {
        ArrayList<Student> students = new ArrayList<>(java.util.List.of(
                new Student(10, "Ana", new ArrayList<>(java.util.List.of(80, 85, 90))),
                new Student(20, "Ben", new ArrayList<>(java.util.List.of(70, 75, 80)))
        ));

        Student result = StudentManagement.findStudentById(students, 20);

        assertNotNull(result);
        assertEquals("Ben", result.getName());
    }

    @Test
    void findStudentByIdReturnsNullForMissingId() throws Exception {
        ArrayList<Student> students = new ArrayList<>(java.util.List.of(
                new Student(10, "Ana", new ArrayList<>(java.util.List.of(80, 85, 90)))
        ));

        Student result = StudentManagement.findStudentById(students, 999);

        assertNull(result);
    }

    @Test
    void sortedStudentsAreOrderedByAverageDescending() throws Exception {
        ArrayList<Student> students = new ArrayList<>(java.util.List.of(
                new Student(1, "A", new ArrayList<>(java.util.List.of(60, 70, 80))),
                new Student(2, "B", new ArrayList<>(java.util.List.of(90, 90, 90))),
                new Student(3, "C", new ArrayList<>(java.util.List.of(50, 50, 50)))
        ));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        StudentManagement.displaySortedByAverage(students);

        System.setOut(originalOut);

        String output = out.toString();
        assertTrue(output.contains("B"));
        assertTrue(output.contains("A"));
        assertTrue(output.contains("C"));
        assertTrue(output.indexOf("B") < output.indexOf("A"));
    }

    @Test
    void readIntHandlesNonNumericInput() throws Exception {
        String input = "abc\n42\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));

        int result = StudentManagement.readInt(scanner, "Enter ID: ");

        assertEquals(42, result);
    }

    @Test
    void readMarkRejectsOutOfRangeValuesAndAcceptsValidOne() throws Exception {
        String input = "101\n50\n";
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));

        int result = StudentManagement.readMark(scanner, "Enter mark: ");

        assertEquals(50, result);
    }

    @Test
    void displayStudentsPrintsAllRecords() throws Exception {
        ArrayList<Student> students = new ArrayList<>(java.util.List.of(
                new Student(1, "A", new ArrayList<>(java.util.List.of(70, 80, 90))),
                new Student(2, "B", new ArrayList<>(java.util.List.of(60, 70, 80)))
        ));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        StudentManagement.displayStudents(students);

        System.setOut(originalOut);

        String output = out.toString();
        assertTrue(output.contains("A"));
        assertTrue(output.contains("B"));
    }
}
