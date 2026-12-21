package br.com.homescholling.usecase.academic.enrollmentassignment.service;

import br.com.homescholling.usecase.academic.classroom.port.out.ClassroomOutputPort;
import br.com.homescholling.usecase.academic.enrollment.port.out.EnrollmentOutputPort;
import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;
import br.com.homescholling.usecase.academic.enrollmentassignment.port.in.EnrollmentAssignmentInputPort;
import br.com.homescholling.usecase.academic.enrollmentassignment.port.out.EnrollmentAssignmentOutputPort;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Application service implementing the EnrollmentAssignment creation use case.
 */
@Service
public class EnrollmentAssignmentService implements EnrollmentAssignmentInputPort {

    private final EnrollmentAssignmentOutputPort repository;
    private final ClassroomOutputPort classroomOutputPort;
    private final EnrollmentOutputPort enrollmentOutputPort;

    public EnrollmentAssignmentService(EnrollmentAssignmentOutputPort repository,
                                       ClassroomOutputPort classroomOutputPort,
                                       EnrollmentOutputPort enrollmentOutputPort) {
        this.repository = repository;
        this.classroomOutputPort = classroomOutputPort;
        this.enrollmentOutputPort = enrollmentOutputPort;
    }

    @Override
    @Transactional
    public EnrollmentAssignment create(EnrollmentAssignment assignment) {
        Objects.requireNonNull(assignment, "assignment is required");

        if (assignment.id() != null) {
            throw new IllegalArgumentException("assignment must not have an ID to be created");
        }
        if (!classroomOutputPort.existsById(assignment.classroomId())) {
            throw new IllegalArgumentException("classroom not found: " + assignment.classroomId());
        }
        if (!enrollmentOutputPort.existsById(assignment.enrollmentId())) {
            throw new IllegalArgumentException("enrollment not found: " + assignment.enrollmentId());
        }

        return repository.save(assignment.withUpdate());
    }
}