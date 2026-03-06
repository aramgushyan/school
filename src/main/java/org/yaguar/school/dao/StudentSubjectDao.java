package org.yaguar.school.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.yaguar.school.entity.Student;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class StudentSubjectDao {
    private final EntityManagerFactory emf;

    public void addStudentToSubject(Long studentId, Long subjectId) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            var seats = (Number) em.createNativeQuery(
                            "SELECT seats FROM subjects WHERE id = ? FOR UPDATE")
                    .setParameter(1, subjectId)
                    .getSingleResult();

            if (seats.longValue() <= 0) {
                throw new RuntimeException("No free seats in subject");
            }

            em.createNativeQuery("INSERT INTO student_subjects (student_id, subject_id) VALUES (?, ?)")
                    .setParameter(1, studentId)
                    .setParameter(2, subjectId)
                    .executeUpdate();

            em.createNativeQuery("UPDATE subjects SET seats = seats - 1 WHERE id = ?")
                    .setParameter(1, subjectId)
                    .executeUpdate();

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void deleteStudentFromSubject(Long studentId, Long subjectId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            em.createNativeQuery(
                            "SELECT seats FROM subjects WHERE id = ? FOR UPDATE")
                    .setParameter(1, subjectId)
                    .getSingleResult();

            var rows = em.createNativeQuery("DELETE FROM student_subjects WHERE student_id = ? AND subject_id = ?  ")
                    .setParameter(1, studentId)
                    .setParameter(2, subjectId)
                    .executeUpdate();

            if (rows == 0)
                throw new EntityNotFoundException("Student with id " + studentId + " and subject id " + subjectId + " not found");

            em.createNativeQuery("UPDATE subjects SET seats = seats + 1 WHERE id = ?")
                    .setParameter(1, subjectId)
                    .executeUpdate();

            em.getTransaction().commit();
        } catch (RuntimeException e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}