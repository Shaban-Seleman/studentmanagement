package com.example.studentmanagement.service;

import java.util.List;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;


public interface StudentService {
    String registerForCourse(Long studentId, Long courseId);
    String dropCourse(Long studentId, Long courseId);
    List<Course> getAllCoursesEnrolledByStudent(Long studentId);
    List<Student> getAllStudents();
    Student getStudentById(Long studentId);
    Student createStudent(Student student);
    void deleteStudent(Long studentId);

    
} 




