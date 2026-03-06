package org.yaguar.school.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record SubjectAddRequest(@NotBlank(message = "Name cannot be blank") String name,
                                @Positive(message = "TeacherId should be positive") Long teacherId,
                                @Positive(message = "Count of seats should be positive") Long seats) {
}
