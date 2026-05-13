package com.example.studentmanagement.model;

public class Course {
    private Long courseId;
    private String title;
    private String instructor;
    private int maxCapacity;
    private int enrolledStudents;
    private double fee;
    private Department department;
    private boolean isWeekendClass;

    public Course() {
        this.isWeekendClass = false; // Default to weekday
    }

    public Course(Long courseId, String title, String instructor, int maxCapacity, int enrolledStudents, double fee) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = enrolledStudents;
        this.fee = fee;
        this.department = Department.ENGINEERING; // Default department
        this.isWeekendClass = false;
    }

    public Course(Long courseId, String title, String instructor, int maxCapacity, int enrolledStudents, double fee, Department department) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = enrolledStudents;
        this.fee = fee;
        this.department = department;
        this.isWeekendClass = false;
    }

    public Course(Long courseId, String title, String instructor, int maxCapacity, int enrolledStudents, double fee, Department department, boolean isWeekendClass) {
        this.courseId = courseId;
        this.title = title;
        this.instructor = instructor;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = enrolledStudents;
        this.fee = fee;
        this.department = department;
        this.isWeekendClass = isWeekendClass;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public int getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(int enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public boolean isWeekendClass() {
        return isWeekendClass;
    }

    public void setWeekendClass(boolean weekendClass) {
        isWeekendClass = weekendClass;
    }
}
