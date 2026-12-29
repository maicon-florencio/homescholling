package br.com.homescholling.usecase.academic.enrollmentassignment.adapter;

import br.com.homescholling.usecase.academic.classroom.adapter.driven.ClassroomJpaRepository;
import br.com.homescholling.usecase.academic.enrollment.adapter.driven.persistence.EnrollmentJpaRepository;
import br.com.homescholling.usecase.academic.enrollmentassignment.converter.EnrollmentAssignmentConverter;
import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;
import br.com.homescholling.usecase.academic.enrollmentassignment.port.out.EnrollmentAssignmentOutputPort;
import org.springframework.stereotype.Component;

/**
 * Driven adapter implementing the EnrollmentAssignmentOutputPort with JPA.
 */
@Component
public class EnrollmentAssignmentPersistenceAdapter implements EnrollmentAssignmentOutputPort {

    private final EnrollmentAssignmentJpaRepository jpaRepository;
    private final ClassroomJpaRepository classroomJpaRepository;
    private final EnrollmentJpaRepository enrollmentJpaRepository;
    private final EnrollmentAssignmentConverter converter;

    public EnrollmentAssignmentPersistenceAdapter(EnrollmentAssignmentJpaRepository jpaRepository,
                                                  ClassroomJpaRepository classroomJpaRepository,
                                                  EnrollmentJpaRepository enrollmentJpaRepository,
                                                  EnrollmentAssignmentConverter converter) {
        this.jpaRepository = jpaRepository;
        this.classroomJpaRepository = classroomJpaRepository;
        this.enrollmentJpaRepository = enrollmentJpaRepository;
        this.converter = converter;
    }

    @Override
    public EnrollmentAssignment save(EnrollmentAssignment assignment) {
        var classroom = classroomJpaRepository.getReferenceById(assignment.classroomId());
        var enrollment = enrollmentJpaRepository.getReferenceById(assignment.enrollmentId());
        var entity = jpaRepository.save(converter.toEntity(assignment, classroom, enrollment));
        return converter.toModel(entity);
    }
}