package org.yaguar.school.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record SubjectUpdateRequest(
        @NotBlank(message = "Name cannot be blank") String name,
        @Positive(message = "TeacherId should be positive") Long teacherId
) {
}
