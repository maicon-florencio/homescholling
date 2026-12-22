-- ============================================================
-- V5__enrollment_assignment_status.sql
-- Adds the status column to enrollment_assignment, mirroring
-- EnrollmentAssignmentEntity (@Enumerated(EnumType.STRING),
-- nullable = false, default PENDING).
-- Values: ACTIVE, INACTIVE, PENDING, BLOCKED.
-- ============================================================

ALTER TABLE enrollment_assignment
    ADD COLUMN status VARCHAR(50) NOT NULL DEFAULT 'PENDING';
