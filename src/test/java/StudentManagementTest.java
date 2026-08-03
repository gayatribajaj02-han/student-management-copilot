import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class StudentManagementTest {

    @Test
    void testFindTopper() throws Exception {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1,"Aman",
                new ArrayList<Integer>(){{add(90);add(95);add(92);}}));

        students.add(new Student(2,"Gayatri",
                new ArrayList<Integer>(){{add(100);add(98);add(99);}}));

        students.add(new Student(3,"Riya",
                new ArrayList<Integer>(){{add(60);add(70);add(65);}}));

        Student topper = StudentManagement.findTopper(students);

        assertEquals("Gayatri", topper.getName());
    }

    @Test
    void testFindStudentById() throws Exception {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1,"Aman",
                new ArrayList<Integer>(){{add(90);}}));

        Student s = StudentManagement.findStudentById(students,1);

        assertEquals(1,s.getId());
    }

    @Test
    void testStudentNotFound() {

        ArrayList<Student> students = new ArrayList<>();

        assertThrows(StudentNotFoundException.class,()->{
            StudentManagement.findStudentById(students,100);
        });
    }

    @Test
    void testSortStudentsByAverage() throws Exception {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1,"A",
                new ArrayList<Integer>(){{add(60);}}));

        students.add(new Student(2,"B",
                new ArrayList<Integer>(){{add(95);}}));

        students.add(new Student(3,"C",
                new ArrayList<Integer>(){{add(80);}}));

        ArrayList<Student> sorted =
                StudentManagement.sortStudentsByAverage(students);

        assertEquals("B",sorted.get(0).getName());
    }
}