-- ============================================================
-- V1__schema_initial.sql
-- Initial schema for homescholling
-- Tables mirror the JPA entities and Hibernate mappings.
-- ============================================================

-- ------------------------------------------------------------
-- person
-- ------------------------------------------------------------
CREATE TABLE person (
    id             BIGSERIAL PRIMARY KEY,
    aggregate_uuid UUID         NOT NULL UNIQUE,
    first_name     VARCHAR(255) NOT NULL,
    last_name      VARCHAR(255) NOT NULL,
    document       VARCHAR(255) NOT NULL UNIQUE,
    class_access_link VARCHAR(255),
    birth_date     DATE,
    street         VARCHAR(255),
    neighborhood   VARCHAR(255),
    zip_code       VARCHAR(255),
    complement     VARCHAR(255),
    city           VARCHAR(255),
    state          VARCHAR(255)
);

-- person_roles (element collection of RoleTypeEnum, stored as STRING)
CREATE TABLE person_roles (
    person_id BIGINT      NOT NULL,
    role      VARCHAR(50) NOT NULL,
    CONSTRAINT fk_person_roles_person
        FOREIGN KEY (person_id) REFERENCES person (id) ON DELETE CASCADE
);

CREATE INDEX idx_person_roles_person ON person_roles (person_id);

-- ------------------------------------------------------------
-- classroom
-- ------------------------------------------------------------
CREATE TABLE classroom (
    id             BIGSERIAL PRIMARY KEY,
    aggregate_uuid UUID         NOT NULL UNIQUE,
    code           VARCHAR(255) NOT NULL UNIQUE,
    subject        VARCHAR(255),
    start_date     DATE,
    update_date    TIMESTAMP,
    end_date       DATE
);

-- ------------------------------------------------------------
-- enrollment
-- ------------------------------------------------------------
CREATE TABLE enrollment (
    id             BIGSERIAL PRIMARY KEY,
    aggregate_uuid UUID      NOT NULL UNIQUE,
    start_date     DATE      NOT NULL,
    update_date    TIMESTAMP,
    end_date       DATE,
    person_id      BIGINT    NOT NULL,
    CONSTRAINT fk_enrollment_person
        FOREIGN KEY (person_id) REFERENCES person (id)
);

CREATE INDEX idx_enrollment_person ON enrollment (person_id);

-- ------------------------------------------------------------
-- enrollment_assignment
-- ------------------------------------------------------------
CREATE TABLE enrollment_assignment (
    id             BIGSERIAL PRIMARY KEY,
    aggregate_uuid UUID    NOT NULL UNIQUE,
    classroom_id   BIGINT  NOT NULL,
    enrollment_id BIGINT  NOT NULL,
    create_date  DATE     NOT NULL,
    update_date  TIMESTAMP,
    end_date     DATE,
    CONSTRAINT fk_enrollment_assignment_classroom
        FOREIGN KEY (classroom_id) REFERENCES classroom (id),
    CONSTRAINT fk_enrollment_assignment_enrollment
        FOREIGN KEY (enrollment_id) REFERENCES enrollment (id)
);

CREATE INDEX idx_enrollment_assignment_classroom ON enrollment_assignment (classroom_id);
CREATE INDEX idx_enrollment_assignment_enrollment ON enrollment_assignment (enrollment_id);
