package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Course;

public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public void addCourse(Course course){
        courses.add(course);
    }

    public Optional<Course> findById(String id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                return Optional.of(c);
            }
        }
        return Optional.empty();
    }

    public List<Course> findAllCourses(){
        return Collections.unmodifiableList(courses);
    }

    public int getTotalCount() {
        return courses.size();
    }

    public boolean isEmpty() {
        return courses.isEmpty();
    }
}
