package com.crio.learning_navigator.repo;

import java.util.List;
import com.crio.learning_navigator.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepo extends JpaRepository<Exam, Long> {
    List<Exam> findByExamName(String examName);
    
}
