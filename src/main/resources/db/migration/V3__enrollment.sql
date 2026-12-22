-- ============================================================
-- V3__enrollment.sql
-- Enrollment table (depends on person).
-- ============================================================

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
