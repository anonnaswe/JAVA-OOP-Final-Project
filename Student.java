package StudentCourseApp;

import java.io.Serializable;

public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentName;
    private String studentId;
    private String department;
    private int batch;
    private String email;

    // Setters and Getters
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public String getStudentName() {
        return studentName;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public String getStudentId() {
        return studentId;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDepartment() {
        return department;
    }

    public void setBatch(int batch) {
        this.batch = batch;
    }
    public int getBatch() {
        return batch;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getEmail() {
        return email;
    }

    // Display student info
    public void showStudentInfo() {
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentId);
        System.out.println("Department: " + department);
        System.out.println("Batch: " + batch);
        System.out.println("Email: " + email);
    }
}