package org.yaguar.school.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.yaguar.school.api.dto.request.TeacherAddRequest;
import org.yaguar.school.api.dto.request.TeacherUpdateRequest;
import org.yaguar.school.api.dto.response.TeacherResponse;
import org.yaguar.school.service.TeacherService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teachers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
@Validated
class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<List<TeacherResponse>> getTeachers() {
        return ResponseEntity.ok().body(teacherService.getTeachers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> getTeacherById(@PathVariable
                                                          @Positive(message = "Id should be positive") Long id) {
        return ResponseEntity.ok().body(teacherService.getTeacherById(id));
    }

    @PostMapping
    public ResponseEntity<Void> addTeacher(@RequestBody @Valid TeacherAddRequest teacherAddRequest) {
        teacherService.addTeacher(teacherAddRequest);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable
                                              @Positive(message = "Id should be positive") Long id) {
        teacherService.deleteTeacher(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateTeacher(@PathVariable @Positive Long id,
                                              @RequestBody @Valid TeacherUpdateRequest teacherUpdateRequest) {
        teacherService.updateTeacher(id, teacherUpdateRequest);
        return ResponseEntity.noContent().build();
    }
}
