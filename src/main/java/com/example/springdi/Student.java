package com.example.springdi;

public class Student {
    private Course course;

    // Constructor injection
    public Student(Course course) {
        this.course = course;
    }

    public void showDetails() {
        System.out.println("Student details:");
        course.displayCourse();
    }
}
