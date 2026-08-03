# Student Management System UML

```mermaid
classDiagram

class Student{
    -int id
    -String name
    -ArrayList<Integer> marks

    +Student(int,String,ArrayList<Integer>)
    +getId()
    +getName()
    +getMarks()
    +getTotal()
    +getAverage()
    +getGrade()
    +toString()
}

class StudentManagement{
    +readInt()
    +readMark()
    +displayStudents()
    +findTopper()
    +findStudentById()
    +sortStudentsByAverage()
    +displaySortedByAverage()
    +loadStudentsFromFile()
    +saveStudentsToFile()
    +main()
}

class StudentManagementGUI

class InvalidMarkException

class StudentNotFoundException

StudentManagement --> Student
StudentManagement --> StudentManagementGUI
Student --> InvalidMarkException
StudentManagement --> StudentNotFoundException
```