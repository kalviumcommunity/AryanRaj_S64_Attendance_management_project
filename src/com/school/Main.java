package com.school;

public class Main {
    public static void main(String[] args) {
        System.out.println("Attendance Management Project");

        // Create Student objects with Indian names
        Student[] students = {
                new Student("Aarav", 101),
                new Student("Isha", 102),
                new Student("Rohan", 103)
        };

        // Create Course objects with Indian context
        Course[] courses = {
                new Course("Mathematics", "M101"),
                new Course("Science", "S102"),
                new Course("Sanskrit", "S103")
        };

        // Display students
        System.out.println("\nStudents:");
        for (Student student : students) {
            student.displayStudent();
        }

        // Display courses
        System.out.println("\nCourses:");
        for (Course course : courses) {
            course.displayCourse();
        }
    }
}