package br.com.homescholling.usecase.academic.enrollment.converter;

import br.com.homescholling.usecase.academic.enrollment.entity.EnrollmentEntity;
import br.com.homescholling.usecase.academic.enrollment.model.Enrollment;
import br.com.homescholling.usecase.academic.person.entity.PersonEntity;
import org.springframework.stereotype.Component;

/**
 * Manual converter between Enrollment domain model and EnrollmentEntity.
 * The model holds a raw personId (PK), while the entity holds a PersonEntity
 * reference (@ManyToOne) — both are resolved here.
 */
@Component
public class EnrollmentConverter {

    public EnrollmentEntity toEntity(Enrollment model, PersonEntity person) {
        if (model == null) {
            return null;
        }
        return new EnrollmentEntity(
            model.id(),
            model.aggregateUuid(),
            model.startDate(),
            model.updateDate(),
            model.endDate(),
            person
        );
    }

    public Enrollment toModel(EnrollmentEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Enrollment(
            entity.getId(),
            entity.getAggregateUuid(),
            entity.getStartDate(),
            entity.getUpdateDate(),
            entity.getEndDate(),
            entity.getPerson() != null ? entity.getPerson().getId() : null
        );
    }
}