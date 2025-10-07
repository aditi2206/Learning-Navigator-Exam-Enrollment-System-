package com.crio.learning_navigator.controller;

import java.util.List;
import com.crio.learning_navigator.dto.StudentResponse;
import com.crio.learning_navigator.entity.Student;
import com.crio.learning_navigator.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

   
    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@RequestBody Student request) {
        StudentResponse student = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Long id, @RequestBody Student request) {
        StudentResponse updated = studentService.updateStudent(id, request);
        return ResponseEntity.ok(updated);
    }

    
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(studentService.findByStudentId(id));
    }

    //POST /students/{student_id}/subjects/{subject_id}
    @PostMapping("/{student_id}/subjects/{subject_id}")
    public ResponseEntity<StudentResponse> enrollSubject(@PathVariable("student_id") Long studentId,
                                                         @PathVariable("subject_id") Long subjectId) {
        return ResponseEntity.ok(studentService.enrollSubject(studentId, subjectId));
        }

    @PostMapping("/{student_id}/exams/{exam_id}")
    public ResponseEntity<StudentResponse> enrollExam(@PathVariable("student_id") Long studentId,
                                                          @PathVariable("exam_id") Long examId) {
            return ResponseEntity.ok(studentService.enrollExam(studentId, examId));
        }

    
}

