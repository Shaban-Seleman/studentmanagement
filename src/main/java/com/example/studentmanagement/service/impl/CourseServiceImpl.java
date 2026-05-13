package com.example.studentmanagement.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Department;
import com.example.studentmanagement.service.CourseService;

@Service
public class CourseServiceImpl implements CourseService {
    private final List<Course> courses = new ArrayList<>();
    private long nextId = 1L;

    //create list of fake courses with different departments
    public CourseServiceImpl() {
        // Engineering Department Courses
        courses.add(new Course(nextId++, "Introduction to Programming", "John Doe", 30, 15, 100.0, Department.ENGINEERING));
        courses.add(new Course(nextId++, "Data Structures and Algorithms", "Jane Smith", 25, 20, 150.0, Department.ENGINEERING));
        courses.add(new Course(nextId++, "Database Systems", "Mike Brown", 30, 10, 200.0, Department.ENGINEERING));   
        courses.add(new Course(nextId++, "Operating Systems", "Sarah Jones", 25, 15, 250.0, Department.ENGINEERING));
        courses.add(new Course(nextId++, "Computer Networks", "David Lee", 30, 20, 300.0, Department.ENGINEERING));
        
        // Medical Department Courses
        courses.add(new Course(nextId++, "Anatomy and Physiology", "Dr. Emily White", 25, 10, 350.0, Department.MEDICAL));
        courses.add(new Course(nextId++, "Medical Biochemistry", "Dr. Robert Green", 20, 8, 400.0, Department.MEDICAL));
        courses.add(new Course(nextId++, "Clinical Practice I", "Dr. Susan Blue", 15, 5, 450.0, Department.MEDICAL));
        
        // Arts Department Courses (Weekday)
        courses.add(new Course(nextId++, "Art History", "Prof. Maria Red", 30, 15, 120.0, Department.ARTS));
        courses.add(new Course(nextId++, "Creative Writing", "Prof. James Yellow", 25, 12, 130.0, Department.ARTS));
        
        // Arts Department Courses (Weekend - should be blocked by policy)
        courses.add(new Course(nextId++, "Weekend Painting Workshop", "Prof. Anna Purple", 20, 8, 140.0, Department.ARTS, true));
        courses.add(new Course(nextId++, "Saturday Photography", "Prof. Chris Orange", 25, 10, 150.0, Department.ARTS, true));
         
    }
    @Override                  
    public List<Course> getAllCourses() { return courses; }

    @Override
    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst()
                .orElse(null);
    }


    
    @Override
    public Course createCourse(Course course) {
        course.setCourseId(nextId++);
        courses.add(course);
        return course;
    }

    @Override
    public void deleteCourse(Long courseId) {        courses.removeIf(c -> c.getCourseId().equals(courseId));
    }

 
}