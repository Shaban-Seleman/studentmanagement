package com.example.studentmanagement.service;

import java.util.List;

import com.example.studentmanagement.model.Course;


public interface CourseService {
    Course getCourseById(Long courseId);
    List<Course> getAllCourses();
    Course createCourse(Course course);
    void deleteCourse(Long courseId);


}
