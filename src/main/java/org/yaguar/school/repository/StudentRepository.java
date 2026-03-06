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

public interface StudentRepository extends JpaRepository<Student, Long> {
    @Query(value = "SELECT * FROM students", nativeQuery = true)
    List<Student> findAll();

    @Query(value = "SELECT * FROM students WHERE id = ?1", nativeQuery = true)
    Optional<Student> findById(Long id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM students WHERE id = ?1", nativeQuery = true)
    int deleteStudentById(Long id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE students SET name = :#{#student.identity.name}, surname = :#{#student.identity.surname}," +
            " patronymic = :#{#student.identity.patronymic}, passport = :#{#student.identity.passport}" +
            " WHERE id = :#{#student.id}", nativeQuery = true)
    int updateStudentById(@Param("student") Student student);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO students (name, surname, patronymic, passport) " +
            "VALUES (:#{#student.identity.name}," +
            " :#{#student.identity.surname}, :#{#student.identity.patronymic}," +
            " :#{#student.identity.passport})", nativeQuery = true)
    void insertStudent(@Param("student") Student student);


    @Query(value = "SELECT * FROM subjects WHERE id IN (SELECT subject_id FROM student_subjects WHERE student_id = ?1)",
            nativeQuery = true)
    List<Subject> findAllSubjectsByStudentId(Long studentId);
}
