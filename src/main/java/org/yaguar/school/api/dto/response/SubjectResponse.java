package org.yaguar.school.api.dto.response;

public record SubjectResponse(Long id, String name, TeacherResponse teacherResponse ,Long seats) {
}
