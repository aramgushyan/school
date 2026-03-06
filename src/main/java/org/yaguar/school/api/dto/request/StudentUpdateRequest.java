package org.yaguar.school.api.dto.request;

import jakarta.validation.Valid;
import org.yaguar.school.entity.Identity;

public record StudentUpdateRequest(@Valid Identity identity) {
}
