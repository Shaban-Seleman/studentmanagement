package com.example.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.service.CourseService;

@RestController
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    //example: http://localhost:8080/courses/1
    @GetMapping("/courses/{id}")//get course by id
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
    @PostMapping("/courses")
    public Course createCourse(Course course) {
        return courseService.createCourse(course);
    }

}
