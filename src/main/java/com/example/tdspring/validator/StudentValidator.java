package com.example.tdspring.validator;

import com.example.tdspring.model.Student;

import java.util.List;

public class StudentValidator {
    public void validate(List<Student> newStudents) {
        for (Student newStudent : newStudents) {
            if(newStudent.getFirstName() == null || newStudent.getFirstName().isBlank()) {
                throw new IllegalArgumentException("First name is required");
            }
            if(newStudent.getLastName() == null || newStudent.getLastName().isBlank()) {
                throw new IllegalArgumentException("Last name is required");
            }
            if (newStudent.getReference() == null || newStudent.getReference().isBlank()) {
                throw new IllegalArgumentException("Reference is required");
            }
        }
    }
}
