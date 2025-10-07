package com.crio.learning_navigator.service;

import java.util.*;
import com.crio.learning_navigator.entity.Subject;
import com.crio.learning_navigator.dto.ExamResponse;
import com.crio.learning_navigator.dto.StudentResponse;
import com.crio.learning_navigator.dto.SubjectResponse;
import com.crio.learning_navigator.entity.Exam;
import com.crio.learning_navigator.entity.Student;
import com.crio.learning_navigator.exception.AlreadyEnrolledException;
import com.crio.learning_navigator.exception.ResourceNotFoundException;
import com.crio.learning_navigator.exception.StudentNotEnrolledException;
import com.crio.learning_navigator.mapper.StudentMapper;
import com.crio.learning_navigator.repo.ExamRepo;
import com.crio.learning_navigator.repo.StudentRepo;
import com.crio.learning_navigator.repo.SubjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory; 

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(ExamService.class);


    @Autowired
    private StudentRepo studentRepo;

    @Autowired
    private SubjectRepo subjectRepo;

    @Autowired
    private ExamRepo examRepo;


    public StudentResponse createStudent(Student request){
        Student newStudent = new Student();
        newStudent.setName(request.getName());
        studentRepo.save(newStudent);

        return StudentMapper.toResponse(newStudent);
        

    }


    public StudentResponse updateStudent(Long id, Student req){
        Student student = studentRepo.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));
         student.setName(req.getName());
         studentRepo.save(student);
         return StudentMapper.toResponse(student);

    }
    public List<StudentResponse> getAllStudents(){
        return studentRepo.findAll().stream()
        .map(StudentMapper::toResponse)
        .toList();
        
    }
    public StudentResponse findByStudentId(Long id){
        Student student = studentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));
        return StudentMapper.toResponse(student);
    }

    public StudentResponse enrollSubject(Long studentId, Long subjectId){
        Student student = studentRepo.findById(studentId)
        .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));

        Subject subject = subjectRepo.findById(subjectId)
        .orElseThrow(() -> new ResourceNotFoundException("Subject does not exist"));

        boolean already = student.getEnrolledSubjects()
                        .stream()
                        .anyMatch(s -> s.getSubjectId().equals(subjectId));
        if (already) {
            throw new AlreadyEnrolledException("Student with id: " + studentId + " has already enrolled in subject");
        }

        student.getEnrolledSubjects().add(subject);
       // subject.getRegisteredStudents().add(student);

        //subjectRepo.save(subject);
        studentRepo.save(student);

        return StudentMapper.toResponse(student);

    }

    public StudentResponse enrollExam(Long studentId, Long examId){
        Student student = studentRepo.findById(studentId)
        .orElseThrow(() -> new ResourceNotFoundException("Student does not exist"));

        Exam exam  = examRepo.findById(examId)
        .orElseThrow(() -> new ResourceNotFoundException("Exam does not exist"));

        if(!student.getEnrolledSubjects().contains(exam.getSubject())){
            throw new StudentNotEnrolledException("Student must be enrolled in subject before enrolling for exam");
        }

        if(student.getRegisteredExams().contains(exam)){
            throw new AlreadyEnrolledException("Student with id: " + studentId +  " has already enrolled for this particular exam with id: " + examId);
        }
        student.getRegisteredExams().add(exam);
        
        studentRepo.save(student);   

        return StudentMapper.toResponse(student);
    }  
}
