package br.com.homescholling.usecase.academic.enrollmentassignment.port.out;

import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;

/**
 * Output port for EnrollmentAssignment persistence.
 */
public interface EnrollmentAssignmentOutputPort {

    EnrollmentAssignment save(EnrollmentAssignment assignment);
}