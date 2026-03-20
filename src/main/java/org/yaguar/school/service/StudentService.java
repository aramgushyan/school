package org.yaguar.school.service;

import org.yaguar.school.api.dto.request.StudentAddRequest;
import org.yaguar.school.api.dto.request.StudentUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;

import java.util.List;

/**
 * Сервис для работы с студентами.
 */
public interface StudentService {
    List<StudentResponse> getStudents();

    /**
     * Получение студента
     * @param id
     * @return StudentResponse
     */
    StudentResponse getStudentById(Long id);

    /**
     *
     * @param studentId точно
     * @return StudentResponse
     */
    List<SubjectResponse> getAllSubjectsByStudentId(Long studentId);

    void deleteStudentById(Long id);

    void addStudent(StudentAddRequest studentAddRequest);

    void updateStudent(Long id, StudentUpdateRequest studentUpdateRequest);
}
