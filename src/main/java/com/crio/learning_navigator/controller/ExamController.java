package com.crio.learning_navigator.controller;

import java.util.List;
import com.crio.learning_navigator.dto.ExamResponse;
import com.crio.learning_navigator.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ExamController {

    @Autowired
    private ExamService examService;

    @PostMapping("/exams/subjects/{subjectId}")
    public ResponseEntity<ExamResponse> createExam(@PathVariable("subjectId") Long subjectId) {
    ExamResponse examResponse = examService.createExam(subjectId);
    return ResponseEntity.status(HttpStatus.CREATED).body(examResponse);
}
    //exam by id
    @GetMapping("/exams/{exam_id}")
    public ResponseEntity<ExamResponse> getExamById(@PathVariable("exam_id") Long id){
        return ResponseEntity.ok(examService.getExamById(id));
    }

    
    //get all exams
    @GetMapping("/exams")
    public ResponseEntity<List<ExamResponse>> getAllExams(){
        return ResponseEntity.ok(examService.getAllExams());
    }


}
