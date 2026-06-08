package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, String durationInWeeks) {
        String id = IdGenerator.nextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.addCourse(course);
        return course;
    }

    public Course findById(String id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found with ID: " + id));
    }

    public List<Course> listAll() {
        return courseRepository.findAllCourses();
    }

    public void activateCourse(String id) {
        Course course = findById(id);
        course.setStatus(CourseStatus.ACTIVE);
    }

    public void deactivateCourse(String id) {
        Course course = findById(id);
        course.setStatus(CourseStatus.INACTIVE);
    }

    public int getTotalCount() {
        return courseRepository.getTotalCount();
    }
}
