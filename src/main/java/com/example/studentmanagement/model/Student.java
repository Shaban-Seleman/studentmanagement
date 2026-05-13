package com.example.studentmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private Long studentId;
    private String name;
    private String email;
    private StudentType studentType;
    private List<Long> enrolledCourseIds;

    public Student() {
        this.enrolledCourseIds = new ArrayList<>();
        this.studentType = StudentType.NORMAL; // Default to NORMAL
    }

    public Student(Long studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.enrolledCourseIds = new ArrayList<>();
        this.studentType = StudentType.NORMAL; // Default to NORMAL
    }

    public Student(Long studentId, String name, String email, StudentType studentType) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.studentType = studentType;
        this.enrolledCourseIds = new ArrayList<>();
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public StudentType getStudentType() {
        return studentType;
    }

    public void setStudentType(StudentType studentType) {
        this.studentType = studentType;
    }

    public List<Long> getEnrolledCourseIds() {
        return enrolledCourseIds;
    }

    public void setEnrolledCourseIds(List<Long> enrolledCourseIds) {
        this.enrolledCourseIds = enrolledCourseIds;
    }

}
