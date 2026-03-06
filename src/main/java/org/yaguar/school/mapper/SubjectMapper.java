package org.yaguar.school.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.yaguar.school.api.dto.request.SubjectAddRequest;
import org.yaguar.school.api.dto.request.SubjectUpdateRequest;
import org.yaguar.school.api.dto.response.SubjectResponse;
import org.yaguar.school.entity.Subject;
import org.yaguar.school.entity.Teacher;

import java.util.List;

@Mapper(componentModel = "spring", uses =  {TeacherMapper.class})
public interface SubjectMapper {
    @Mapping(target = "teacherResponse", source = "subject.teacher")
    SubjectResponse toResponse(Subject subject);

    List<SubjectResponse> toResponseList(List<Subject> subjects);

    @Mapping(target = "teacher.id", source = "teacherId")
    Subject toEntity(SubjectAddRequest subjectAddRequest);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "teacher.id", source = "subjectUpdateRequest.teacherId")
    Subject toEntity(SubjectUpdateRequest subjectUpdateRequest, Long id);
}
