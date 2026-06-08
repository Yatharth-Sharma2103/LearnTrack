package com.airtribe.learntrack.service;

import java.time.LocalDate;
import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository,
        CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public Enrollment enroll(String courseId, String studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(()-> new EntityNotFoundException("Student not found with ID: " + studentId));

        if(!student.isActive())  throw new EntityNotFoundException("Student is inactive" + studentId);

        Course course = courseRepository.findById(courseId).orElseThrow(()-> new EntityNotFoundException("Course not found with ID: " + courseId));

        if(!course.isActive())  throw new EntityNotFoundException("Course is inactive" + courseId);

        String id = IdGenerator.nextEnrollmentId();
        Enrollment enrollment = new Enrollment(id,studentId,courseId, LocalDate.now(), EnrollmentStatus.ACTIVE);
        enrollmentRepository.addEnrollment(enrollment);
        return enrollment;
    }

    public List<Enrollment> listByStudent(String studentId) {
        studentRepository.findById(studentId)
            .orElseThrow(() -> new EntityNotFoundException("Student not found with ID: " + studentId));
        return enrollmentRepository.findByStudentId(studentId);
    }
    public void markCompleted(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
            .orElseThrow(() -> new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId));
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
    }
    public void markCancelled(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
            .orElseThrow(() -> new EntityNotFoundException("Enrollment not found with ID: " + enrollmentId));
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
    }

}
