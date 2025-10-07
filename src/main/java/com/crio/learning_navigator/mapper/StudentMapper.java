package com.crio.learning_navigator.mapper;

import com.crio.learning_navigator.dto.ExamResponse;
import com.crio.learning_navigator.dto.StudentResponse;
import com.crio.learning_navigator.dto.SubjectResponse;
import com.crio.learning_navigator.entity.Student;

public class StudentMapper {

    public static StudentResponse toResponse(Student student) {
        return new StudentResponse(
            student.getRegistrationId(),
            student.getName(),
            student.getEnrolledSubjects()
                   .stream()
                   .map(subject -> new SubjectResponse(subject.getSubjectId(), subject.getSubjectName().toUpperCase()))
                   .toList(),
            student.getRegisteredExams()
                   .stream()
                   .map(exam -> new ExamResponse(exam.getExamId(),
                   exam.getSubject().getSubjectName().toUpperCase()))
                   .toList()
        );
    }
    
}
