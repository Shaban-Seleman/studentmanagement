package com.example.studentmanagement.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.AuditLog;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.NotificationRequest;
import com.example.studentmanagement.model.PolicyContext;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.StudentType;
import com.example.studentmanagement.model.ValidationResult;
import com.example.studentmanagement.service.AuditService;
import com.example.studentmanagement.service.CourseService;
import com.example.studentmanagement.service.NotificationService;
import com.example.studentmanagement.service.PolicyEngine;
import com.example.studentmanagement.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
    private final List<Student> students = new ArrayList<>();
    private final CourseService courseService;
    private final NotificationService notificationService;
    private final PolicyEngine policyEngine;
    private final AuditService auditService;
    private long nextId = 1L;
    private final Random random = new Random();

    public StudentServiceImpl(CourseService courseService, NotificationService notificationService, 
                             PolicyEngine policyEngine, AuditService auditService) {
        this.courseService = courseService;
        this.notificationService = notificationService;
        this.policyEngine = policyEngine;
        this.auditService = auditService;
        // Initialize with sample students of different types for billing testing
        students.add(new Student(nextId++, "Alice Johnson", "alice@example.com", StudentType.SCHOLARSHIP));
        students.add(new Student(nextId++, "Bob Smith", "bob@example.com", StudentType.NORMAL));
        students.add(new Student(nextId++, "Carol White", "carol@example.com", StudentType.INTERNATIONAL));
        students.add(new Student(nextId++, "David Lee", "david@example.com", StudentType.SCHOLARSHIP));
        students.add(new Student(nextId++, "Emma Davis", "emma@example.com", StudentType.NORMAL));
    }

    @Override
    public String registerForCourse(Long studentId, Long courseId) {
        // Find student
        Student student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);

        if (student == null) {
            // Log failed registration attempt
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Student not found", "FAILED"
            ));
            return "ERROR:STUDENT_NOT_FOUND";
        }

        // Find course
        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            // Log failed registration attempt
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Course not found", "FAILED"
            ));
            return "ERROR:COURSE_NOT_FOUND";
        }

        // Rule 1: Check if course is full
        if (course.getEnrolledStudents() >= course.getMaxCapacity()) {
            // Log failed registration attempt
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Course is full", "FAILED"
            ));
            return "ERROR:COURSE_FULL";
        }

        // Rule 2: Check if student already registered for this course
        if (student.getEnrolledCourseIds().contains(courseId)) {
            // Log failed registration attempt
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Already registered for this course", "FAILED"
            ));
            return "ERROR:ALREADY_REGISTERED";
        }

        // Rule 3: Check if student has reached maximum 5 courses
        if (student.getEnrolledCourseIds().size() >= 5) {
            // Log failed registration attempt
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Maximum course limit reached (5 courses)", "FAILED"
            ));
            return "ERROR:MAX_COURSES_REACHED";
        }

        // POLICY ENGINE: Validate against department-specific policy
        PolicyContext policyContext = new PolicyContext(
            student, 
            course, 
            student.getEnrolledCourseIds().size()
        );
        
        ValidationResult policyResult = policyEngine.validateRegistration(policyContext);
        
        if (!policyResult.isValid()) {
            // Log failed registration due to policy violation
            auditService.logAction(new AuditLog(
                "REGISTER", studentId, courseId, 
                "Policy validation failed: " + policyResult.getMessage(), 
                "FAILED"
            ));
            return "ERROR:POLICY_VIOLATION:" + policyResult.getMessage();
        }

        // All validations passed - register student
        student.getEnrolledCourseIds().add(courseId);
        
        // Update course enrollment count
        course.setEnrolledStudents(course.getEnrolledStudents() + 1);

        // Generate transaction ID
        String transactionId = "REG-" + String.format("%05d", random.nextInt(100000));

        // Log successful registration
        auditService.logAction(new AuditLog(
            "REGISTER", studentId, courseId, 
            "Successfully registered. Transaction ID: " + transactionId + 
            ". Policy applied: " + policyResult.getPolicyApplied(),
            "SUCCESS"
        ));

        // Send notifications (non-blocking - don't fail registration if notifications fail)
        try {
            sendRegistrationNotification(student, course, transactionId);
        } catch (Exception e) {
            System.err.println("⚠️  Warning: Failed to send notifications: " + e.getMessage());
            // Don't fail registration due to notification failures
        }

        return "SUCCESS:" + transactionId;
    }

    @Override
    public String dropCourse(Long studentId, Long courseId) {
        // Find student
        Student student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);

        if (student == null) {
            // Log failed drop attempt
            auditService.logAction(new AuditLog(
                "DROP", studentId, courseId, 
                "Student not found", "FAILED"
            ));
            return "ERROR:STUDENT_NOT_FOUND";
        }

        // Find course
        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            // Log failed drop attempt
            auditService.logAction(new AuditLog(
                "DROP", studentId, courseId, 
                "Course not found", "FAILED"
            ));
            return "ERROR:COURSE_NOT_FOUND";
        }

        // Check if student is enrolled in this course
        if (!student.getEnrolledCourseIds().contains(courseId)) {
            // Log failed drop attempt
            auditService.logAction(new AuditLog(
                "DROP", studentId, courseId, 
                "Student is not enrolled in this course", "FAILED"
            ));
            return "ERROR:NOT_ENROLLED";
        }

        // Remove student from course
        student.getEnrolledCourseIds().remove(courseId);
        
        // Update course enrollment count
        if (course.getEnrolledStudents() > 0) {
            course.setEnrolledStudents(course.getEnrolledStudents() - 1);
        }

        // Log successful drop
        auditService.logAction(new AuditLog(
            "DROP", studentId, courseId, 
            "Successfully dropped from course",
            "SUCCESS"
        ));

        return "SUCCESS:Dropped from course";
    }

    /**
     * Send registration confirmation notifications through all available channels
     */
    private void sendRegistrationNotification(Student student, Course course, String transactionId) {
        String message = String.format(
            "Congratulations %s! You have been successfully registered for '%s' (Transaction ID: %s)",
            student.getName(),
            course.getTitle(),
            transactionId
        );

        NotificationRequest notificationRequest = new NotificationRequest(
            student.getStudentId(),
            student.getEmail(),
            message,
            transactionId
        );

        notificationService.sendNotification(notificationRequest);
    }

    @Override
    public List<Course> getAllCoursesEnrolledByStudent(Long studentId) {
        Student student = students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);

        if (student == null) {
            return new ArrayList<>();
        }

        // Get all courses that the student is enrolled in
        return student.getEnrolledCourseIds().stream()
                .map(courseId -> courseService.getCourseById(courseId))
                .filter(course -> course != null)
                .collect(Collectors.toList());
    }

    @Override
    public List<Student> getAllStudents() {
        return students;
    }

    @Override
    public Student getStudentById(Long studentId) {
        return students.stream()
                .filter(s -> s.getStudentId().equals(studentId))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Student createStudent(Student student) {
        student.setStudentId(nextId++);
        students.add(student);
        return student;
    }

    @Override
    public void deleteStudent(Long studentId) {
        students.removeIf(s -> s.getStudentId().equals(studentId));
    }
}
