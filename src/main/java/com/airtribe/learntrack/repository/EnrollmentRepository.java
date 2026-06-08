package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentRepository {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollment e) {
        enrollments.add(e);
    }

    public Optional<Enrollment> findById(String id) {
        for(Enrollment e : enrollments) {
            if(e.getId().equals(id)){
                return Optional.of(e);
            }
        }
        return Optional.empty();
    }

    public List<Enrollment> findByStudentId(String studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.getStudentId().equals(studentId)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Enrollment> findAll(){
        return Collections.unmodifiableList(enrollments);
    }

    public int getTotalCount() {
        return enrollments.size();
    }

    public boolean isEmpty() {
        return enrollments.isEmpty();
    }
}
