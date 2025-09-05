package com.school;

public class Course {
    private String courseName;
    private String courseCode;

    // Constructor
    public Course(String courseName, String courseCode) {
        this.courseName = courseName;
        this.courseCode = courseCode;
    }

    // Getters
    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    // Display course details
    public void displayCourse() {
        System.out.println("Course Name: " + courseName + ", Course Code: " + courseCode);
    }
}