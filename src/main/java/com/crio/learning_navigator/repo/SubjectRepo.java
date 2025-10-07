package com.crio.learning_navigator.repo;

import java.util.List;
import com.crio.learning_navigator.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepo extends JpaRepository<Subject, Long> {
    List<Subject> findBySubjectName(String subjectName);
}
