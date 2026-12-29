-- ============================================================
-- V2__classroom.sql
-- Classroom table.
-- ============================================================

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
