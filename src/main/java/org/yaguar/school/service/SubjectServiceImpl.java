package org.yaguar.school.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yaguar.school.api.dto.request.SubjectAddRequest;
import org.yaguar.school.api.dto.request.SubjectUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;
import org.yaguar.school.mapper.StudentMapper;
import org.yaguar.school.mapper.SubjectMapper;
import org.yaguar.school.repository.SubjectRepository;
import org.yaguar.school.repository.TeacherRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
class SubjectServiceImpl implements SubjectService {
    private final SubjectRepository subjectRepository;
    private final TeacherRepository teacherRepository;
    private final StudentMapper studentMapper;
    private final SubjectMapper subjectMapper;

    @Override
    public List<SubjectResponse> getAll() {
        return subjectMapper.toResponseList(subjectRepository.findAll());
    }

    @Override
    public List<StudentResponse> getAllStudentsBySubjectId(Long subjectId) {
        var students = subjectRepository.findAllStudentsBySubjectId(subjectId);
        return studentMapper.toResponseList(students);
    }

    @Override
    public SubjectResponse getById(Long id) {
        var subject = subjectRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Subject with id: " + id + " not found"));
        var teacher = teacherRepository.findById(subject.getTeacher().getId())
                .orElseThrow(() -> new EntityNotFoundException("Teacher with id: " + subject.getTeacher().getId() + " not found"));
        subject.setTeacher(teacher);
        return subjectMapper.toResponse(subject);
    }

    @Override
    public void deleteById(Long id) {
        var rows = subjectRepository.deleteSubjectById(id);
        if (rows == 0) {
            throw new EntityNotFoundException("Subject with id: " + id + " not found");
        }
    }

    @Override
    public void addSubject(SubjectAddRequest subjectAddRequest) {
        var teacher = teacherRepository.findById(subjectAddRequest.teacherId())
                .orElseThrow(() -> new EntityNotFoundException("Teacher with id: " + subjectAddRequest.teacherId()
                        + " not found"));

        var subject = subjectMapper.toEntity(subjectAddRequest);
        subjectRepository.insertSubject(subject);
    }

    @Override
    public void updateSubject(Long id, SubjectUpdateRequest subjectUpdateRequest) {
        var teacher = teacherRepository.findById(subjectUpdateRequest.teacherId())
                .orElseThrow(() -> new EntityNotFoundException("Teacher with id: " + subjectUpdateRequest.teacherId()
                        + " not found"));

        var subject = subjectMapper.toEntity(subjectUpdateRequest, id);
        subjectRepository.updateSubject(subject);
    }
}
