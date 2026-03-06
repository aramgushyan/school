package org.yaguar.school.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yaguar.school.dao.StudentSubjectDao;
import org.yaguar.school.repository.StudentRepository;
import org.yaguar.school.repository.SubjectRepository;

@Service
@RequiredArgsConstructor
public class StudentSubjectServiceImpl implements StudentSubjectService {
    private final StudentSubjectDao studentSubjectDao;
    private final StudentRepository studentRepository;
    private final SubjectRepository subjectRepository;

    @Override
    public void addStudentToSubject(Long studentId, Long subjectId) {
        var student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student with id: " + studentId + " not found"));
        var subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new EntityNotFoundException("Subject with id: " + subjectId + " not found"));

        studentSubjectDao.addStudentToSubject(studentId, subjectId);
    }

    @Override
    public void deleteStudentFromSubject(Long studentId, Long subjectId) {
        studentSubjectDao.deleteStudentFromSubject(studentId, subjectId);
    }
}
