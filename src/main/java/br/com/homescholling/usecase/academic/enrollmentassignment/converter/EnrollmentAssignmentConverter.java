package br.com.homescholling.usecase.academic.enrollmentassignment.converter;

import br.com.homescholling.usecase.academic.classroom.entity.ClassroomEntity;
import br.com.homescholling.usecase.academic.enrollment.entity.EnrollmentEntity;
import br.com.homescholling.usecase.academic.enrollmentassignment.entity.EnrollmentAssignmentEntity;
import br.com.homescholling.usecase.academic.enrollmentassignment.model.EnrollmentAssignment;
import org.springframework.stereotype.Component;

/**
 * Manual converter between EnrollmentAssignment domain model and entity.
 * The model holds raw classroomId/enrollmentId (PKs), while the entity
 * holds ClassroomEntity/EnrollmentEntity references (@ManyToOne).
 */
@Component
public class EnrollmentAssignmentConverter {

    public EnrollmentAssignmentEntity toEntity(EnrollmentAssignment model,
                                               ClassroomEntity classroom,
                                               EnrollmentEntity enrollment) {
        if (model == null) {
            return null;
        }
        return new EnrollmentAssignmentEntity(
            model.id(),
            model.aggregateUuid(),
            classroom,
            enrollment,
            model.createDate(),
            model.updateDate(),
            model.endDate(),
            model.status()
        );
    }

    public EnrollmentAssignment toModel(EnrollmentAssignmentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new EnrollmentAssignment(
            entity.getId(),
            entity.getAggregateUuid(),
            entity.getClassroom() != null ? entity.getClassroom().getId() : null,
            entity.getEnrollment() != null ? entity.getEnrollment().getId() : null,
            entity.getCreateDate(),
            entity.getUpdateDate(),
            entity.getEndDate(),
            entity.getStatus()
        );
    }
}
