-- ============================================================
-- V1__person.sql
-- Person table and its role collection.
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
