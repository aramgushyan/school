package org.yaguar.school.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.yaguar.school.entity.Teacher;

import java.util.List;
import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    @Query(value = "SELECT * FROM teachers", nativeQuery = true)
    List<Teacher> findAll();

    @Query(value = "SELECT * FROM teachers WHERE id = ?1", nativeQuery = true)
    Optional<Teacher> findById(Long id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM teachers WHERE id = ?1", nativeQuery = true)
    int deleteTeacherById(Long id);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO teachers (name, surname, patronymic, passport) " +
            "VALUES (:#{#teacher.identity.name}," +
            " :#{#teacher.identity.surname}, :#{#teacher.identity.patronymic}," +
            " :#{#teacher.identity.passport})", nativeQuery = true)
    void insertTeacher(@Param("teacher") Teacher teacher);

    @Modifying
    @Transactional
    @Query(value = "UPDATE teachers SET name = :#{#teacher.identity.name}, surname = :#{#teacher.identity.surname}," +
            " patronymic = :#{#teacher.identity.patronymic}, passport = :#{#teacher.identity.passport}" +
            " WHERE id = :#{#teacher.id}", nativeQuery = true)
    int updateTeacherById(@Param("teacher") Teacher teacher);
}
