package StudentCourseApp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class StudentAndCoursePanel implements Serializable {

    private static final long serialVersionUID = 1L;

    private Student student;
    private List<Course> courses;

    public StudentAndCoursePanel(Student student) {
        this.student = student;
        this.courses = new ArrayList<>();
    }

    // Add a student
    public void addStudent(Student student) {
        this.student = student;
    }

    // Add a course
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    // Remove student
    public void removeStudent() {
        this.student = null;
    }

    // Remove a course by index
    public void removeCourse(int index) {
        if (index >= 0 && index < courses.size()) {
            courses.remove(index);
        }
    }

    public Student getStudent() {
        return student;
    }

    public List<Course> getCourses() {
        return courses;
    }

    // Update student info
    public void updateStudentInfo() {
        if (student != null) {
            student.showStudentInfo();
            System.out.println("Enter new details to update:");
            // Example: just reassigning same values
            student.setStudentName(student.getStudentName());
            student.setStudentId(student.getStudentId());
            student.setDepartment(student.getDepartment());
            student.setBatch(student.getBatch());
            student.setEmail(student.getEmail());
            System.out.println("Student information updated successfully.");
        } else {
            System.out.println("No student information available to update.");
        }
    }

    // Update a course info by index
    public void updateCourseInfo(int index) {
        if (index >= 0 && index < courses.size()) {
            Course course = courses.get(index);
            System.out.println("Current Course Information:");
            System.out.println("Course Name: " + course.getCourseName());
            System.out.println("Course ID: " + course.getCourseId());
            System.out.println("Course Credit: " + course.getCredit());
            System.out.println("Enter new details to update:");
            // Example: just reassigning same values
            course.setCourseName(course.getCourseName());
            course.setCourseId(course.getCourseId());
            course.setCredit(course.getCredit());
            System.out.println("Course information updated successfully.");
        } else {
            System.out.println("No course information available at this index.");
        }
    }

    // Display info
    public void displayInfo() {
        System.out.println("Student Information:");
        if (student != null) {
            student.showStudentInfo();
        } else {
            System.out.println("No student information available.");
        }

        System.out.println("\nCourses Information:");
        if (!courses.isEmpty()) {
            double totalCredits = 0;
            for (int i = 0; i < courses.size(); i++) {
                Course course = courses.get(i);
                System.out.println((i + 1) + ". Name: " + course.getCourseName() +
                        ", ID: " + course.getCourseId() +
                        ", Credit: " + course.getCredit());
                totalCredits += course.getCredit();
            }
            System.out.println("Total Courses: " + courses.size());
            System.out.println("Total Credits: " + totalCredits);
        } else {
            System.out.println("No courses available.");
        }
    }
}