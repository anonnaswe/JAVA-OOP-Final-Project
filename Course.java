package StudentCourseApp;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;

    // Individual course info
    private String coursename;
    private String courseid;
    private double credit;

    // Multiple courses per student
    private List<Course> courses;
    private double totalCredits;
    private int totalCourses;

    // Constructors
    public Course() {
        courses = new ArrayList<>();
        totalCredits = 0;
        totalCourses = 0;
    }

    public Course(String coursename, String courseid, double credit) {
        this();
        this.coursename = coursename;
        this.courseid = courseid;
        this.credit = credit;
    }

    // Setters and Getters for individual course
    public void setCourseName(String coursename) {
        this.coursename = coursename;
    }
    public String getCourseName() {
        return coursename;
    }

    public void setCourseId(String courseid) {
        this.courseid = courseid;
    }
    public String getCourseId() {
        return courseid;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }
    public double getCredit() {
        return credit;
    }

    // Add a course to the student's list
    public void addCourse(Course course) {
        courses.add(course);
        totalCourses = courses.size();
        totalCredits += course.credit;
    }

    // Remove a course
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            totalCourses = courses.size();
            totalCredits = 0;
            for (Course c : courses) {
                totalCredits += c.credit;
            }
        }
    }

    // Display info for a single course
    public void showCourseInfo() {
        System.out.println("Course Name: " + coursename);
        System.out.println("Course ID: " + courseid);
        System.out.println("Course Credit: " + credit);
    }

    // Display all courses for the student
    public void showAllCourses() {
        System.out.println("Total Courses: " + totalCourses);
        System.out.println("Total Credits: " + totalCredits);
        for (Course c : courses) {
            System.out.println(" - " + c.coursename + " (" + c.credit + " credits)");
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public double getTotalCredits() {
        return totalCredits;
    }

    public int getTotalCourses() {
        return totalCourses;
    }
}
