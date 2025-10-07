package com.crio.learning_navigator.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponse {
    private Long id;
    private String name;
    private List<SubjectResponse> enrolledSubjects;   
    private List<ExamResponse> enrolledExams = new ArrayList<>(); 
    
}
