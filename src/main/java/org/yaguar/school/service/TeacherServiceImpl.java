package org.yaguar.school.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yaguar.school.api.dto.request.TeacherAddRequest;
import org.yaguar.school.api.dto.request.TeacherUpdateRequest;
import org.yaguar.school.api.dto.response.TeacherResponse;
import org.yaguar.school.entity.Teacher;
import org.yaguar.school.mapper.TeacherMapper;
import org.yaguar.school.repository.TeacherRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
class TeacherServiceImpl implements TeacherService {
    private final TeacherMapper teacherMapper;
    private final TeacherRepository teacherRepository;

    @Override
    public TeacherResponse getTeacherById(long id) {
        var teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Teacher with id: " + id + " not found"));
        return teacherMapper.toResponse(teacher);
    }

    @Override
    public List<TeacherResponse> getTeachers() {
        return teacherMapper.toResponseList(teacherRepository.findAll());
    }

    @Override
    public void addTeacher(TeacherAddRequest teacherAddRequest) {
        var identity = teacherAddRequest.identity();
        teacherRepository.insertTeacher(teacherMapper.toEntity(teacherAddRequest));
    }

    @Override
    public void updateTeacher(Long id, TeacherUpdateRequest teacherUpdateRequest) {
        var teacher = teacherMapper.toEntity(teacherUpdateRequest, id);
        var rows = teacherRepository.updateTeacherById(teacher);

        if (rows == 0) {
            throw new EntityNotFoundException("Teacher with id: " + id + " not found");
        }
    }

    @Override
    public void deleteTeacher(Long id) {
        if (teacherRepository.deleteTeacherById(id) == 0) {
            throw new EntityNotFoundException("Teacher with id: " + id + " not found");
        }
    }
}
