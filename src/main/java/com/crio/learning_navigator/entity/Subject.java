package com.crio.learning_navigator.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Subject {

    @Id
    @GeneratedValue
    private Long subjectId;

    @Column(unique = true)
    private String subjectName;

    @ManyToMany(mappedBy = "enrolledSubjects")
    private List<Student> registeredStudents = new ArrayList<>();

}
