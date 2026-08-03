import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

/**
 * Swing-based GUI for managing student records.
 */
public class StudentManagementGUI extends JFrame {
    private final ArrayList<Student> students;
    private final DefaultTableModel tableModel;
    private final JTextField idField;
    private final JTextField nameField;
    private final JTextField subject1Field;
    private final JTextField subject2Field;
    private final JTextField subject3Field;
    private final JTextField searchField;

    public StudentManagementGUI() {
        students = StudentManagement.loadStudentsFromFile(StudentManagement.DATA_FILE);

        setTitle("Student Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));

        idField = new JTextField();
        nameField = new JTextField();
        subject1Field = new JTextField();
        subject2Field = new JTextField();
        subject3Field = new JTextField();
        searchField = new JTextField();

        formPanel.add(new JLabel("ID:"));
        formPanel.add(idField);
        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Subject 1:"));
        formPanel.add(subject1Field);
        formPanel.add(new JLabel("Subject 2:"));
        formPanel.add(subject2Field);
        formPanel.add(new JLabel("Subject 3:"));
        formPanel.add(subject3Field);

        JButton addButton = new JButton("Add Student");
        addButton.addActionListener(this::addStudent);

        JButton saveButton = new JButton("Save to File");
        saveButton.addActionListener(e -> StudentManagement.saveStudentsToFile(students, StudentManagement.DATA_FILE));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(saveButton);

        JPanel searchPanel = new JPanel(new BorderLayout());
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search"));
        searchPanel.add(new JLabel("Search by ID:"), BorderLayout.WEST);
        searchPanel.add(searchField, BorderLayout.CENTER);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(this::searchStudent);
        searchPanel.add(searchButton, BorderLayout.EAST);

        String[] columns = {"ID", "Name", "Subject 1", "Subject 2", "Subject 3", "Total", "Average", "Grade"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton sortButton = new JButton("Sort by Average");
        sortButton.addActionListener(e -> refreshTable(StudentManagement.sortStudentsByAverage(students)));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(formPanel, BorderLayout.NORTH);
        topPanel.add(buttonPanel, BorderLayout.CENTER);
        topPanel.add(searchPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(sortButton, BorderLayout.SOUTH);

        refreshTable(students);
        setVisible(true);
    }

    private void addStudent(ActionEvent event) {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String name = nameField.getText().trim();
            ArrayList<Integer> marks = new ArrayList<>();
            marks.add(Integer.parseInt(subject1Field.getText().trim()));
            marks.add(Integer.parseInt(subject2Field.getText().trim()));
            marks.add(Integer.parseInt(subject3Field.getText().trim()));

            Student student = new Student(id, name, marks);
            students.add(student);
            refreshTable(students);
            clearForm();
            JOptionPane.showMessageDialog(this, "Student added successfully.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric values.");
        } catch (InvalidMarkException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void searchStudent(ActionEvent event) {
        try {
            int searchId = Integer.parseInt(searchField.getText().trim());
            Student student = StudentManagement.findStudentById(students, searchId);
            JOptionPane.showMessageDialog(this, student.toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        } catch (StudentNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshTable(ArrayList<Student> studentsToShow) {
        tableModel.setRowCount(0);
        for (Student student : studentsToShow) {
            tableModel.addRow(new Object[]{
                    student.getId(),
                    student.getName(),
                    student.getMarks().get(0),
                    student.getMarks().get(1),
                    student.getMarks().get(2),
                    student.getTotal(),
                    student.getAverage(),
                    student.getGrade()
            });
        }
    }

    private void clearForm() {
        idField.setText("");
        nameField.setText("");
        subject1Field.setText("");
        subject2Field.setText("");
        subject3Field.setText("");
    }
}
