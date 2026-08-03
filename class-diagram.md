```mermaid
classDiagram
    class Student {
        -int id
        -String name
        -ArrayList~Integer~ marks
        +Student(int id, String name, ArrayList~Integer~ marks)
        +int getId()
        +String getName()
        +ArrayList~Integer~ getMarks()
        +int getTotal()
        +double getAverage()
        +String getGrade()
        +String toString()
    }

    class StudentManagement {
        -String DATA_FILE
        +static int readInt(Scanner sc, String prompt)
        +static int readMark(Scanner sc, String prompt)
        +static void displayStudents(ArrayList~Student~ students)
        +static Student findTopper(ArrayList~Student~ students)
        +static Student findStudentById(ArrayList~Student~ students, int searchId)
        +static void displaySortedByAverage(ArrayList~Student~ students)
        +static ArrayList~Student~ loadStudentsFromFile(String fileName)
        +static void saveStudentsToFile(ArrayList~Student~ students, String fileName)
        +static void main(String[] args)
    }

    class InvalidMarkException {
        +InvalidMarkException(String message)
    }

    class StudentNotFoundException {
        +StudentNotFoundException(String message)
    }

    StudentManagement ..> Student : uses
    StudentManagement ..> InvalidMarkException : throws
    StudentManagement ..> StudentNotFoundException : throws
    Student ..> InvalidMarkException : throws
```
