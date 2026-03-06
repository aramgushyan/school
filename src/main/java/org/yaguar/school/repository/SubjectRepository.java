package org.yaguar.school.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.yaguar.school.entity.Student;
import org.yaguar.school.entity.Subject;

import java.util.List;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    @Query(value = "SELECT * FROM subjects", nativeQuery = true)
    @Override
    List<Subject> findAll();


    @Query(value = "SELECT * FROM subjects WHERE id = ?1", nativeQuery = true)
    Optional<Subject> findById(Long id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM subjects WHERE id = ?1", nativeQuery = true)
    int deleteSubjectById(Long id);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO subjects (name, teacher_id, seats)" +
            " VALUES (:#{#subject.name}," +
            " :#{#subject.teacher.id}, :#{#subject.seats})", nativeQuery = true)
    void insertSubject(@Param("subject") Subject subject);

    @Modifying
    @Transactional
    @Query(value = "UPDATE subjects SET name = :#{#subject.name}, teacher_id = :#{#subject.teacher.id}" +
            " WHERE id = :#{#subject.id}", nativeQuery = true)
    void updateSubject(@Param("subject") Subject subject);

    @Query(value = "SELECT * FROM students WHERE id IN (SELECT student_id FROM student_subjects WHERE subject_id = ?1)",
            nativeQuery = true)
    List<Student> findAllStudentsBySubjectId(Long subjectId);
}
