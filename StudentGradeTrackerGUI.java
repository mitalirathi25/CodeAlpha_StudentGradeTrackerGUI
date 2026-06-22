import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTrackerGUI extends JFrame {

    private JTextField nameField;
    private JTextField gradeField;
    private JTextArea displayArea;

    private ArrayList<Student> students;

    public StudentGradeTrackerGUI() {

        students = new ArrayList<>();

        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        panel.add(gradeField);

        JButton addButton = new JButton("Add Student");
        JButton reportButton = new JButton("Generate Report");

        panel.add(addButton);
        panel.add(reportButton);

        displayArea = new JTextArea();
        displayArea.setEditable(false);

        add(panel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addStudent());

        reportButton.addActionListener(e -> generateReport());
    }

    private void addStudent() {
        try {
            String name = nameField.getText();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Enter student name!");
                return;
            }

            double grade = Double.parseDouble(gradeField.getText());

            students.add(new Student(name, grade));

            JOptionPane.showMessageDialog(this,
                    "Student Added Successfully!");

            nameField.setText("");
            gradeField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid grade.");
        }
    }

    private void generateReport() {

        if (students.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No student data available.");
            return;
        }

        double total = 0;
        double highest = students.get(0).grade;
        double lowest = students.get(0).grade;

        String highestStudent = students.get(0).name;
        String lowestStudent = students.get(0).name;

        StringBuilder report = new StringBuilder();

        report.append("===== STUDENT REPORT =====\n\n");

        for (Student s : students) {

            report.append("Name: ")
                  .append(s.name)
                  .append(" | Grade: ")
                  .append(s.grade)
                  .append("\n");

            total += s.grade;

            if (s.grade > highest) {
                highest = s.grade;
                highestStudent = s.name;
            }

            if (s.grade < lowest) {
                lowest = s.grade;
                lowestStudent = s.name;
            }
        }

        double average = total / students.size();

        report.append("\n----------------------------\n");
        report.append("Average Score : ")
              .append(String.format("%.2f", average))
              .append("\n");

        report.append("Highest Score : ")
              .append(highest)
              .append(" (")
              .append(highestStudent)
              .append(")\n");

        report.append("Lowest Score : ")
              .append(lowest)
              .append(" (")
              .append(lowestStudent)
              .append(")\n");

        displayArea.setText(report.toString());
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new StudentGradeTrackerGUI().setVisible(true);
        });
    }
        }
