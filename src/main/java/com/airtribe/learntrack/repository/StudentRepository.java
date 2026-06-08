package com.airtribe.learntrack.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import com.airtribe.learntrack.entity.Student;

public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public Optional<Student> findById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }

    public List<Student> findAllStudents(){
        return Collections.unmodifiableList(students);
    }

    public boolean updateStudent(Student updated) {
        for(int i=0;i<students.size();i++){
            if (students.get(i).getId().equals(updated.getId())){
                students.set(i, updated);
                return true;
            }
        }
        return false;
    }

    public int getTotalCount() {
        return students.size();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }
}
