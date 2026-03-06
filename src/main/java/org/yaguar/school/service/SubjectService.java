package org.yaguar.school.service;

import org.yaguar.school.api.dto.request.SubjectAddRequest;
import org.yaguar.school.api.dto.request.SubjectUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;

import java.util.List;

public interface SubjectService {
    List<SubjectResponse> getAll();

    List<StudentResponse> getAllStudentsBySubjectId(Long subjectId);

    SubjectResponse getById(Long id);

    void deleteById(Long id);

    void addSubject(SubjectAddRequest subjectAddRequest);

    void updateSubject(Long id, SubjectUpdateRequest subjectUpdateRequest);
}
