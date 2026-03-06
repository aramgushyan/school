package org.yaguar.school.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.yaguar.school.api.dto.request.SubjectAddRequest;
import org.yaguar.school.api.dto.request.SubjectUpdateRequest;
import org.yaguar.school.api.dto.response.StudentResponse;
import org.yaguar.school.api.dto.response.SubjectResponse;
import org.yaguar.school.service.SubjectService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/subjects")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Validated
class SubjectController {
    private final SubjectService subjectService;

    @GetMapping
    public ResponseEntity<List<SubjectResponse>> getAllSubjects() {
        return ResponseEntity.ok(subjectService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponse> getSubjectById(@PathVariable
                                                          @Positive(message = "Id should be positive") Long id) {
        return ResponseEntity.ok(subjectService.getById(id));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<StudentResponse>> getAllStudentsBySubjectId(@PathVariable
                                                                           @Positive(message = "Id should be positive") Long id) {
        var students = subjectService.getAllStudentsBySubjectId(id);
        return ResponseEntity.ok(students);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubjectById(@PathVariable
                                                  @Positive(message = "Id should be positive") Long id) {
        subjectService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<Void> addSubject(@RequestBody @Valid SubjectAddRequest subjectAddRequest) {
        subjectService.addSubject(subjectAddRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateSubjectById(@PathVariable
                                                  @Positive(message = "Id should be positive") Long id,
                                                  @RequestBody @Valid SubjectUpdateRequest subjectUpdateRequest) {
        subjectService.updateSubject(id, subjectUpdateRequest);
        return ResponseEntity.noContent().build();
    }
}
