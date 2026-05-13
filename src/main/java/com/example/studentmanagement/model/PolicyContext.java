package com.example.studentmanagement.model;

public class PolicyContext {
    private Student student;
    private Course course;
    private int currentEnrollmentCount;

    public PolicyContext() {
    }

    public PolicyContext(Student student, Course course, int currentEnrollmentCount) {
        this.student = student;
        this.course = course;
        this.currentEnrollmentCount = currentEnrollmentCount;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public int getCurrentEnrollmentCount() {
        return currentEnrollmentCount;
    }

    public void setCurrentEnrollmentCount(int currentEnrollmentCount) {
        this.currentEnrollmentCount = currentEnrollmentCount;
    }
}
