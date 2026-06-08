package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(String firstName, String lastName, int batch) {
        String id = IdGenerator.nextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        studentRepository.addStudent(student);
        return student;
    }

    public Student addStudent(String firstName, String lastName, String email, int batch) {
        String id = IdGenerator.nextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentRepository.addStudent(student);
        return student;
    }

    public Student findById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with ID: " + id));
    }

    public List<Student> findAll() {
        return studentRepository.findAllStudents();
    }

    public void deactivateStudent(String id) {
        Student student = findById(id);
        student.setActive(false);
    }

    public int getTotalCount() {
        return studentRepository.getTotalCount();
    }
}
