package org.yaguar.school.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

@Embeddable
@Getter
@AllArgsConstructor
public class Identity {

    @Column(nullable = false)
    @NotBlank(message = "Name cannot be blank")
    @Length(min = 3, message = "Name must be at least 3 characters long")
    private String name;

    @Column(nullable = false)
    @NotBlank(message = "Surname cannot be blank")
    @Length(min = 3, message = "Surname must be at least 3 characters long")
    private String surname;

    @Length(min = 3, message = "Patronymic must be at least 3 characters long")
    private String patronymic;

    @Column(nullable = false, unique = true)
    @Pattern(regexp = "^[0-9]{4}$", message = "Passport must contain exactly 4 digits")
    private String passport;

    protected Identity() {
    }
}