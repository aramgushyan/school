package org.yaguar.school.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "student_subjects")
@Getter
@Setter
public class StudentSubject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne()
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    private Student student;

    @ManyToOne()
    @JoinColumn(name = "subject_id", nullable = false, unique = true)
    private Subject subject;
}
