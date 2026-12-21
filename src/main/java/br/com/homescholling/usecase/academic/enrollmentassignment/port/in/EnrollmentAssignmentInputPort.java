package br.com.homescholling.usecase.academic.enrollmentassignment.port.in;

import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;

/**
 * Input port for EnrollmentAssignment operations.
 */
public interface EnrollmentAssignmentInputPort {

    /**
     * Creates and persists a new EnrollmentAssignment.
     */
    EnrollmentAssignment create(EnrollmentAssignment assignment);
}