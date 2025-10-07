package com.crio.learning_navigator.service;

import java.util.ArrayList;
import java.util.List;
import com.crio.learning_navigator.dto.SubjectResponse;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.repo.SubjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepo subjectRepo;

    public SubjectResponse createSubject(Subject req){
        Subject newSubject = new Subject();
        newSubject.setSubjectName(req.getSubjectName());

        //  List<Subject> subjects = subjectRepo.findBySubjectName(newSubject.getSubjectName());
        //  if(subjects.size() == 0){
        //      subjectRepo.save(newSubject);
        //  }
        subjectRepo.save(newSubject);
        
        return new SubjectResponse(newSubject.getSubjectId(), newSubject.getSubjectName());
    }

    public Subject updateSubject(Long id, Subject req){
        Subject subject = subjectRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Subject does not exist"));

        subject.setSubjectName(req.getSubjectName());

        return subjectRepo.save(subject);
    }

    public List<SubjectResponse> getAllSubjects(){
        List<Subject> subjects = subjectRepo.findAll();
        List<SubjectResponse> result = new ArrayList<>();
        for(Subject s : subjects){
            SubjectResponse response = new SubjectResponse(s.getSubjectId(), s.getSubjectName());
            result.add(response);
        }
        return result;
    }

    public SubjectResponse getSubjectById(Long id){
        Subject subject = subjectRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Subject does not exist"));

        return new SubjectResponse(subject.getSubjectId(), subject.getSubjectName());
    }   

    public void deleteSubjectByIds(List<Long> ids){
        for(Long id : ids){
            subjectRepo.deleteById(id);
        }
    }
    
    
    
}
