package org.yaguar.school.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.yaguar.school.api.dto.request.TeacherAddRequest;
import org.yaguar.school.api.dto.request.TeacherUpdateRequest;
import org.yaguar.school.api.dto.response.TeacherResponse;
import org.yaguar.school.entity.Teacher;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    TeacherResponse toResponse(Teacher teacher);

    List<TeacherResponse> toResponseList(List<Teacher> teachers);

    Teacher toEntity(TeacherAddRequest teacherAddRequest);

    @Mapping(target = "id", source = "id")
    Teacher toEntity(TeacherUpdateRequest teacherUpdateRequest, Long id);
}
