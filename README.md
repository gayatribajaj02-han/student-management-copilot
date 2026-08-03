# Student Management System

A simple Java console application for managing student records. It lets you enter student details, calculate totals and averages, assign grades, search by ID, sort students by performance, and save/load records from a text file.

## Features

- Enter student ID, name, and three subject marks
- Calculate:
  - total marks
  - average marks
  - letter grade
- Find the top-performing student
- Search for a student by ID
- Display students sorted by average marks in descending order
- Save student data to a file and reload it later
- Validate marks so they must be between 0 and 100
- Custom exception handling for invalid marks and missing students

## Project Files

- Student.java - Represents a student and contains grade/average calculations
- StudentManagement.java - Handles input, processing, search, sorting, and persistence
- InvalidMarkException.java - Custom exception for invalid marks
- StudentNotFoundException.java - Custom exception for missing student searches
- StudentTest.java - JUnit 5 tests for the core behavior

## How to Compile

From the project root, run:

```bash
javac Student.java StudentManagement.java InvalidMarkException.java StudentNotFoundException.java
```

## How to Run

```bash
java StudentManagement
```

## How to Run the Tests

If you have Maven installed, run:

```bash
mvn test
```

## Example Usage

When the program starts, it will prompt for student information such as:

```text
Enter details for student 1
ID: 101
Name: Alice
Marks for subject 1: 90
Marks for subject 2: 85
Marks for subject 3: 88
```

After entering data, it will display:
- all student records
- the topper
- a student lookup result
- students sorted by average marks
- saved data written to students.txt

## Data File

Student data is stored in a text file named:

```text
students.txt
```

Each line contains:

```text
id,name,mark1,mark2,mark3
```
