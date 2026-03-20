package org.yaguar.school.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.yaguar.school.api.dto.request.StudentAddRequest;
import org.yaguar.school.api.dto.request.StudentUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;
import org.yaguar.school.mapper.StudentMapper;
import org.yaguar.school.mapper.SubjectMapper;
import org.yaguar.school.repository.StudentRepository;

import java.util.List;
/**
 * Реализация {@link StudentService}
 */
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final SubjectMapper subjectMapper;

    @Override
    public List<StudentResponse> getStudents() {
        return studentMapper.toResponseList(studentRepository.findAll());
    }

    /**
     *
     * @param id
     * @return StudentResponse
     */
    @Override
    public StudentResponse getStudentById(Long id) {
        var student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student with id: " + id + " not found"));
        return studentMapper.toResponse(student);
    }

    @Override
    public List<SubjectResponse> getAllSubjectsByStudentId(Long studentId) {
        var subjects = studentRepository.findAllSubjectsByStudentId(studentId);
        return subjectMapper.toResponseList(subjects);
    }

    @Override
    public void deleteStudentById(Long id) {
        if (studentRepository.deleteStudentById(id) == 0)
            throw new EntityNotFoundException("Student with id: " + id + " not found");
    }

    @Override
    public void addStudent(StudentAddRequest studentAddRequest) {
        var student = studentMapper.toEntity(studentAddRequest);
        studentRepository.insertStudent(student);
    }

    @Override
    public void updateStudent(Long id, StudentUpdateRequest studentUpdateRequest) {
        var student = studentMapper.toEntity(studentUpdateRequest, id);
        var rows = studentRepository.updateStudentById(student);

        if (rows == 0)
            throw new EntityNotFoundException("Student with id: " + id + " not found");
    }
}
