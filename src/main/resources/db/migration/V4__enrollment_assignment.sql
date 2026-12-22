-- ============================================================
-- V4__enrollment_assignment.sql
-- EnrollmentAssignment table (the link between classroom and enrollment).
-- ============================================================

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
