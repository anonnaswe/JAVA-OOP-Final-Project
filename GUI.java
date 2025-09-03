package StudentCourseApp;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class GUI extends JFrame {

    private List<StudentAndCoursePanel> studentCourseList = new ArrayList<>();
    private static final String DATA_FILE = "student_course_data.dat";

    private JTextArea displayArea;

    public GUI() {
        setTitle("Student Course Management");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 3, 10, 10));
        JButton addBtn = new JButton("Add Student & Courses");
        JButton updateBtn = new JButton("Update Student/Courses");
        JButton deleteBtn = new JButton("Delete Student");
        JButton showBtn = new JButton("Show Info");
        JButton saveBtn = new JButton("Save Data");
        JButton restoreBtn = new JButton("Restore Data");
        JButton exitBtn = new JButton("Exit");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(showBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(restoreBtn);
        buttonPanel.add(exitBtn);

        // Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);

        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button Actions
        addBtn.addActionListener(e -> addStudentWithCourses());
        updateBtn.addActionListener(e -> updateStudentCourses());
        deleteBtn.addActionListener(e -> deleteStudent());
        showBtn.addActionListener(e -> showInfo());
        saveBtn.addActionListener(e -> saveData());
        restoreBtn.addActionListener(e -> restoreData());
        exitBtn.addActionListener(e -> System.exit(0));
    }

    private void addStudentWithCourses() {
        // Student Info
        String name = JOptionPane.showInputDialog("Enter Student Name:");
        String id = JOptionPane.showInputDialog("Enter Student ID:");
        String dept = JOptionPane.showInputDialog("Enter Department:");
        int batch = Integer.parseInt(JOptionPane.showInputDialog("Enter Batch:"));
        String email = JOptionPane.showInputDialog("Enter Email:");

        Student student = new Student();
        student.setStudentName(name);
        student.setStudentId(id);
        student.setDepartment(dept);
        student.setBatch(batch);
        student.setEmail(email);

        StudentAndCoursePanel panel = new StudentAndCoursePanel(student);

        // Multiple Courses
        int totalCourses = Integer.parseInt(JOptionPane.showInputDialog("How many courses for this student?"));
        for (int i = 0; i < totalCourses; i++) {
            String courseName = JOptionPane.showInputDialog("Enter Course " + (i + 1) + " Name:");
            String courseId = JOptionPane.showInputDialog("Enter Course " + (i + 1) + " ID:");
            double credit = Double.parseDouble(JOptionPane.showInputDialog("Enter Course " + (i + 1) + " Credit:"));

            Course course = new Course();
            course.setCourseName(courseName);
            course.setCourseId(courseId);
            course.setCredit(credit);

            panel.addCourse(course);
        }

        studentCourseList.add(panel);
        displayArea.append("Student & Courses Added Successfully!\n");
    }

    private void updateStudentCourses() {
        if (studentCourseList.isEmpty()) {
            displayArea.append("No records to update.\n");
            return;
        }
        int index = Integer.parseInt(JOptionPane.showInputDialog(
                "Enter student record number (0 to " + (studentCourseList.size() - 1) + "):"));
        if (index >= 0 && index < studentCourseList.size()) {
            StudentAndCoursePanel panel = studentCourseList.get(index);

            String newName = JOptionPane.showInputDialog("Enter new Student Name:", panel.getStudent().getStudentName());
            panel.getStudent().setStudentName(newName);

            String newDept = JOptionPane.showInputDialog("Enter new Department:", panel.getStudent().getDepartment());
            panel.getStudent().setDepartment(newDept);

            // Update each course
            List<Course> courses = panel.getCourses();
            for (int i = 0; i < courses.size(); i++) {
                Course c = courses.get(i);
                String newCourseName = JOptionPane.showInputDialog("Enter new name for Course " + (i + 1) + ":",
                        c.getCourseName());
                c.setCourseName(newCourseName);
                double newCredit = Double.parseDouble(JOptionPane.showInputDialog("Enter new credit for Course " + (i + 1) + ":",
                        c.getCredit()));
                c.setCredit(newCredit);
            }

            displayArea.append("Record updated successfully!\n");
        } else {
            displayArea.append("Invalid record number!\n");
        }
    }

    private void deleteStudent() {
        if (studentCourseList.isEmpty()) {
            displayArea.append("No records to delete.\n");
            return;
        }
        int index = Integer.parseInt(JOptionPane.showInputDialog(
                "Enter student record number (0 to " + (studentCourseList.size() - 1) + "):"));
        if (index >= 0 && index < studentCourseList.size()) {
            DataRetrieve.backupData(studentCourseList);
            studentCourseList.remove(index);
            displayArea.append("Record deleted (backup created).\n");
        } else {
            displayArea.append("Invalid record number!\n");
        }
    }

    private void showInfo() {
        if (studentCourseList.isEmpty()) {
            displayArea.append("No records found.\n");
            return;
        }
        displayArea.append("---- Student & Courses Info ----\n");
        for (int i = 0; i < studentCourseList.size(); i++) {
            StudentAndCoursePanel panel = studentCourseList.get(i);
            displayArea.append("Record " + i + ":\n");
            if (panel.getStudent() != null) {
                displayArea.append("Student Name: " + panel.getStudent().getStudentName() + "\n");
                displayArea.append("Student ID: " + panel.getStudent().getStudentId() + "\n");
                displayArea.append("Department: " + panel.getStudent().getDepartment() + "\n");
                displayArea.append("Batch: " + panel.getStudent().getBatch() + "\n");
                displayArea.append("Email: " + panel.getStudent().getEmail() + "\n");
            }

            List<Course> courses = panel.getCourses();
            double totalCredits = 0;
            for (int j = 0; j < courses.size(); j++) {
                Course c = courses.get(j);
                displayArea.append("Course " + (j + 1) + " Name: " + c.getCourseName() + "\n");
                displayArea.append("Course " + (j + 1) + " ID: " + c.getCourseId() + "\n");
                displayArea.append("Course " + (j + 1) + " Credit: " + c.getCredit() + "\n");
                totalCredits += c.getCredit();
            }
            displayArea.append("Total Courses: " + courses.size() + "\n");
            displayArea.append("Total Credits: " + totalCredits + "\n");
            displayArea.append("-----------------------------\n");
        }
    }

    private void saveData() {
        AppFileHandling.saveList(studentCourseList, DATA_FILE);
        displayArea.append("Data saved successfully!\n");
    }

    private void restoreData() {
        List<StudentAndCoursePanel> restored = DataRetrieve.restoreData();
        if (restored != null) {
            studentCourseList = restored;
            displayArea.append("Data restored from backup!\n");
        } else {
            displayArea.append("No backup found.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GUI().setVisible(true));
    }
}