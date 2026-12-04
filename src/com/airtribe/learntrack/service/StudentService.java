package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Method overloading: Add student WITH email
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireValidEmail(email);
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), email.trim(), batch.trim());
        studentRepository.save(student);
        return student;
    }

    // Overloaded method: Add student WITHOUT email
    public Student addStudent(String firstName, String lastName, String batch) {
        InputValidator.requireNonBlank(firstName, "First name");
        InputValidator.requireNonBlank(lastName, "Last name");
        InputValidator.requireNonBlank(batch, "Batch");

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), batch.trim());
        studentRepository.save(student);
        return student;
    }

    public List<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student not found with ID: " + id);
        }
        return student;
    }

    public Student updateStudent(int id, String newEmail, String newBatch) {
        Student student = findStudentById(id);
        if (newEmail != null && !newEmail.trim().isEmpty()) {
            InputValidator.requireValidEmail(newEmail);
            student.setEmail(newEmail.trim());
        }
        if (newBatch != null && !newBatch.trim().isEmpty()) {
            student.setBatch(newBatch.trim());
        }
        return student;
    }

    public void deactivateStudent(int id) {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void removeStudent(int id) {
        if (!studentRepository.deleteById(id)) {
            throw new EntityNotFoundException("Cannot delete. Student not found with ID: " + id);
        }
    }
}