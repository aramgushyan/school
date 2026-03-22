CREATE SCHEMA IF NOT EXISTS ${schema_name};

CREATE TABLE ${schema_name}.student_subjects
(
    id         BIGSERIAL NOT NULL,
    student_id BIGINT    NOT NULL,
    subject_id BIGINT    NOT NULL,
    CONSTRAINT pk_student_subjects PRIMARY KEY (id)
);


CREATE TABLE ${schema_name}.students
(
    id         BIGSERIAL    NOT NULL,
    name       VARCHAR(255) NOT NULL,
    surname    VARCHAR(255) NOT NULL,
    patronymic VARCHAR(255),
    passport   VARCHAR(255) NOT NULL,
    CONSTRAINT pk_students PRIMARY KEY (id)
);

CREATE TABLE ${schema_name}.subjects
(
    id         BIGSERIAL    NOT NULL,
    name       VARCHAR(255) NOT NULL,
    teacher_id BIGINT,
    seats      BIGINT       NOT NULL,
    CONSTRAINT pk_subjects PRIMARY KEY (id)
);

CREATE TABLE ${schema_name}.teachers
(
    id         BIGSERIAL    NOT NULL,
    name       VARCHAR(255) NOT NULL,
    surname    VARCHAR(255) NOT NULL,
    patronymic VARCHAR(255),
    passport   VARCHAR(255) NOT NULL,
    CONSTRAINT pk_teachers PRIMARY KEY (id)
);

ALTER TABLE ${schema_name}.students
    ADD CONSTRAINT uc_students_passport UNIQUE (passport);

ALTER TABLE ${schema_name}.teachers
    ADD CONSTRAINT uc_teachers_passport UNIQUE (passport);

ALTER TABLE ${schema_name}.student_subjects
    ADD CONSTRAINT uc_student_subject_unique UNIQUE (student_id, subject_id);

ALTER TABLE ${schema_name}.student_subjects
    ADD CONSTRAINT FK_STUDENT_SUBJECTS_ON_STUDENT FOREIGN KEY (student_id) REFERENCES ${schema_name}.students (id);

ALTER TABLE ${schema_name}.student_subjects
    ADD CONSTRAINT FK_STUDENT_SUBJECTS_ON_SUBJECT FOREIGN KEY (subject_id) REFERENCES ${schema_name}.subjects (id)
        ON DELETE CASCADE;

ALTER TABLE ${schema_name}.subjects
    ADD CONSTRAINT FK_SUBJECTS_ON_TEACHER FOREIGN KEY (teacher_id) REFERENCES ${schema_name}.teachers (id)
        ON DELETE SET NULL;