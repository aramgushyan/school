package org.yaguar.school.service;

import org.yaguar.school.api.dto.request.StudentAddRequest;
import org.yaguar.school.api.dto.request.StudentUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;

import java.util.List;

public interface StudentService {
    List<StudentResponse> getStudents();

    StudentResponse getStudentById(Long id);

    List<SubjectResponse> getAllSubjectsByStudentId(Long studentId);

    void deleteStudentById(Long id);

    void addStudent(StudentAddRequest studentAddRequest);

    void updateStudent(Long id, StudentUpdateRequest studentUpdateRequest);
}
