package StudentCourseApp;

import java.io.Serializable;
import java.util.List;

public class Enrollment implements Serializable {
    private static final long serialVersionUID = 1L;

    private Student student;
    private Course courses; // This will hold multiple courses
    private String semester;
    private String year;

    public Enrollment() {
    }

    // Student
    public void setStudent(Student student) {
        this.student = student;
    }
    public Student getStudent() {
        return this.student;
    }

    // Courses
    public void setCourses(Course courses) {
        this.courses = courses;
    }
    public Course getCourses() {
        return this.courses;
    }

    // Semester
    public void setSemester(String semester) {
        this.semester = semester;
    }
    public String getSemester() {
        return this.semester;
    }

    // Year
    public void setYear(String year) {
        this.year = year;
    }
    public String getYear() {
        return this.year;
    }

    // Print Enrollment Info
    public void printEnrollmentInfo() {
        if (student != null) {
            System.out.println("Student Name: " + student.getStudentName());
            System.out.println("Student ID: " + student.getStudentId());
        } else {
            System.out.println("Student: None");
        }

        if (courses != null) {
            System.out.println("Total Courses: " + courses.totalcourses);
            System.out.println("Total Credits: " + courses.totalcredits);
            System.out.println("Courses enrolled:");
            for (Course c : courses.getCourses()) {
                System.out.println(" - " + c.getCourseName() + " (" + c.getCredit() + " credits)");
            }
        } else {
            System.out.println("Courses: None");
        }

        System.out.println("Semester: " + semester + ", Year: " + year);
    }
}