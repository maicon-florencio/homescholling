package br.com.homescholling.usecase.enrollmentassignment.port.out;

import br.com.homescholling.usecase.enrollmentassignment.model.EnrollmentAssignment;

/**
 * Output port for EnrollmentAssignment persistence.
 */
public interface EnrollmentAssignmentOutputPort {

    EnrollmentAssignment save(EnrollmentAssignment assignment);
}