package com.crio.learning_navigator.controller;

import java.util.List;
import com.crio.learning_navigator.dto.SubjectResponse;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    
    @PostMapping
    public ResponseEntity<SubjectResponse> createSubject(@RequestBody Subject request) {
        SubjectResponse subject = subjectService.createSubject(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(subject);
    }

    @GetMapping("/{subject_id}")
    public ResponseEntity<SubjectResponse> getSubjectById(@PathVariable("subject_id") Long id){
        return ResponseEntity.ok(subjectService.getSubjectById(id));
    }

    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects(){
        return ResponseEntity.ok(subjectService.getAllSubjects());
    }

    @DeleteMapping("/delete")
    public void deleteSubjectByIds(@RequestParam("ids") List<Long> ids){
        subjectService.deleteSubjectByIds(ids);
    }

    
}
