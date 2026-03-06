package org.yaguar.school.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.yaguar.school.api.dto.request.StudentAddRequest;
import org.yaguar.school.api.dto.request.StudentUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;
import org.yaguar.school.service.StudentService;
import org.yaguar.school.service.StudentSubjectService;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
@Validated
class StudentController {
    private final StudentService studentService;
    private final StudentSubjectService studentSubjectService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getStudents() {
        return ResponseEntity.ok(studentService.getStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable
                                                          @Positive(message = "Id should be positive") Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @GetMapping("/{id}/subjects")
    public ResponseEntity<List<SubjectResponse>> getSubjectsByStudentId(@PathVariable
                                                                        @Positive(message = "Id should be positive") Long id) {
        var subjects = studentService.getAllSubjectsByStudentId(id);
        return ResponseEntity.ok(subjects);
    }

    @PostMapping
    public ResponseEntity<Void> addStudent(@RequestBody @Valid StudentAddRequest studentAddRequest) {
        studentService.addStudent(studentAddRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/{id}/subjects/{subjectId}")
    public ResponseEntity<Void> addStudentSubject(@PathVariable @Positive(message = "Id should be positive") Long id,
                                                  @PathVariable  @Positive(message = "subjectId should be positive") Long subjectId) {
        studentSubjectService.addStudentToSubject(id, subjectId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}/subjects/{subjectId}")
    public ResponseEntity<Void> deleteStudentSubject(@PathVariable @Positive(message = "Id should be positive") Long id,
                                                     @PathVariable  @Positive(message = "subjectId should be positive") Long subjectId) {
        studentSubjectService.deleteStudentFromSubject(id, subjectId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable
                                                  @Positive(message = "Id should be positive") Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateStudent(@PathVariable @Positive(message = "Id should be positive") Long id,
                                              @RequestBody @Valid StudentUpdateRequest studentUpdateRequest) {
        studentService.updateStudent(id, studentUpdateRequest);
        return ResponseEntity.noContent().build();
    }
}
