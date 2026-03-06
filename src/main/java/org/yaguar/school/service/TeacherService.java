package org.yaguar.school.service;

import org.yaguar.school.api.dto.request.TeacherAddRequest;
import org.yaguar.school.api.dto.request.TeacherUpdateRequest;
import org.yaguar.school.api.dto.response.TeacherResponse;

import java.util.List;

public interface TeacherService {
    public TeacherResponse getTeacherById(long id);

    public List<TeacherResponse> getTeachers();

    void addTeacher(TeacherAddRequest teacherAddRequest);

    void updateTeacher(Long id, TeacherUpdateRequest teacherUpdateRequest);

    void deleteTeacher(Long id);
}
