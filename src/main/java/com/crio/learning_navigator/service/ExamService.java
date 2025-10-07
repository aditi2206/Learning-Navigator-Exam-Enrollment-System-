package com.crio.learning_navigator.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.crio.learning_navigator.dto.ExamResponse;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.repo.ExamRepo;
import com.crio.learning_navigator.repo.SubjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class ExamService {

    private static final Logger log = LoggerFactory.getLogger(ExamService.class);

    
    @Autowired
    private ExamRepo examRepo;

    @Autowired
    private SubjectRepo subjectRepo;

    public ExamResponse createExam(Long subjectId){
        
        Exam newExam = new Exam();

        Subject subject = subjectRepo.findById(subjectId)
        .orElseThrow(() -> new ResourceNotFoundException("Subject does not exist"));

        newExam.setSubject(subject);
        newExam.setExamName(subject.getSubjectName() + " EXAM");

        List<Exam> exams = examRepo.findByExamName(newExam.getExamName());
        if(exams.size() == 0){
            examRepo.save(newExam);
        }

        return new ExamResponse(newExam.getExamId(), newExam.getExamName());
    }
        
    

    public ExamResponse getExamById(Long id){
        Exam exam = examRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Exam does not exists"));
        return new ExamResponse(exam.getExamId(), exam.getSubject().getSubjectName());
    }

    public List<ExamResponse> getAllExams(){
        List<ExamResponse> result = new ArrayList<>();
        List<Exam> exams = examRepo.findAll();
        for(Exam e : exams){
            ExamResponse examResponse = new ExamResponse(e.getExamId(), e.getSubject().getSubjectName());
            result.add(examResponse);
        }
        return result;
    }



    
}
