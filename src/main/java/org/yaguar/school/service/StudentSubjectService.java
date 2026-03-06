package org.yaguar.school.service;

import org.yaguar.school.api.dto.response.StudentResponse;

import java.util.List;

public interface StudentSubjectService {
    void addStudentToSubject(Long studentId, Long subjectId);

    void deleteStudentFromSubject(Long studentId, Long subjectId);
}
