package org.yaguar.school.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.yaguar.school.api.dto.request.StudentAddRequest;
import org.yaguar.school.api.dto.request.StudentUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.entity.Student;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentResponse toResponse(Student student);

    List<StudentResponse> toResponseList(List<Student> students);

    Student toEntity(StudentAddRequest studentAddRequest);

    @Mapping(target = "id",source = "id")
    Student toEntity(StudentUpdateRequest studentUpdateRequest,Long id);
}
