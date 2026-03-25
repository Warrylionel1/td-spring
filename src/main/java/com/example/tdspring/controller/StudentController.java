package com.example.tdspring.controller;

import com.example.tdspring.exception.BadRequestException;
import com.example.tdspring.model.Student;
import com.example.tdspring.service.StudentService;
import com.example.tdspring.validator.StudentValidator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    StudentValidator studentValidator = new StudentValidator();
    StudentService studentService = new StudentService();

    @PostMapping("/students")
    public ResponseEntity<?> createStudents(@RequestBody List<Student> newStudents) {
        try {
            studentValidator.validate(newStudents);
        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .header("Content-Type", "text/plain")
                    .body(e.getMessage());
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content-Type", "application/json")
                .body(studentService.addStudents(newStudents));
    }

}
