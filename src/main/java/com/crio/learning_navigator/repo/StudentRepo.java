package com.crio.learning_navigator.repo;

import com.crio.learning_navigator.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {
    
}
